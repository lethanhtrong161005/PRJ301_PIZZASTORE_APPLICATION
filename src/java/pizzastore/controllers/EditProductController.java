package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Category;
import pizzastore.model.Product;
import pizzastore.model.Supplier;
import pizzastore.services.CategoriesService;
import pizzastore.services.ProductService;
import pizzastore.services.SupplierService;
import pizzastore.utils.Base64Utils;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024 
)
@WebServlet(name = "EditProductController", urlPatterns = {Const.EDIT_PRODUCT_URL})
public class EditProductController extends HttpServlet {

    private ProductService productService = new ProductService();
    private CategoriesService categoriesService = new CategoriesService();
    private SupplierService supplierService = new SupplierService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String encodedAction = request.getParameter("action");
        String action = Base64Utils.decode(encodedAction);

        if ("SHOW".equalsIgnoreCase(action)) {
            loadFormEdit(request, response);
        } else if ("EDIT".equalsIgnoreCase(action)) {
            edit(request, response);
        }
    }

    private void edit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int productId = Integer.parseInt(Base64Utils.decode(request.getParameter("id")));
            String productName = request.getParameter("productName");
            int supplierId = Integer.parseInt(request.getParameter("supplierId"));
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            String quantityPerUnit = request.getParameter("quantityPerUnit");
            double unitPrice = Double.parseDouble(request.getParameter("unitPrice"));
            String description = request.getParameter("description");
            boolean isPizzaOfTheWeek = Boolean.parseBoolean(request.getParameter("isPizzaOfTheWeek"));
            boolean isStatus = Boolean.parseBoolean(request.getParameter("isStatus"));
            Part productImage = request.getPart("productImage");

            String uploadPath = Const.IMAGE_UPLOAD_DIR;

            BaseResponse<HashMap<String, List<String>>> result = productService.edit(
                    productId, productName, supplierId, categoryId, quantityPerUnit,
                    unitPrice, productImage, description, isPizzaOfTheWeek, isStatus, uploadPath
            );

            if (result.isSuccess()) {
                String url = RedirectUtils.
                        buildRedirectURL(
                                request.getContextPath(),
                                Const.ADMIN_URL,
                                "Edit Successfully !",
                                "success");
                response.sendRedirect(url);
                return;
            } else {
                request.setAttribute("fieldErrors", result.getData());
                request.setAttribute("messages", result.getMessages());
                request.setAttribute("type", "danger");

                request.setAttribute("productId", productId);
                request.setAttribute("productName", productName);
                request.setAttribute("supplierId", supplierId);
                request.setAttribute("categoryId", categoryId);
                request.setAttribute("quantityPerUnit", quantityPerUnit);
                request.setAttribute("unitPrice", unitPrice);
                request.setAttribute("description", description);
                request.setAttribute("isPizzaOfTheWeek", isPizzaOfTheWeek);
                request.setAttribute("isStatus", isStatus);

                loadFormEdit(request, response);
            }

        } catch (Exception e) {
            log("EditProductController ERROR: " + e.getMessage());
            request.setAttribute("messages", Arrays.asList("Internal error: " + e.getMessage()));
            request.setAttribute("type", "danger");
            loadFormEdit(request, response);
        }
    }

    private void loadFormEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String encodedId = request.getParameter("id");
            String id = Base64Utils.decode(encodedId);
            BaseResponse<Product> baseResponse = productService.getById(id);
            if (baseResponse.isSuccess()) {
                request.setAttribute("product", baseResponse.getData());
            } else {
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "danger");
            }

            BaseResponse<List<Supplier>> responseSupplier = supplierService.getAll();
            if (responseSupplier.isSuccess()) {
                request.setAttribute("suppliers", responseSupplier.getData());
            } else {
                request.setAttribute("messages", responseSupplier.getMessages());
                request.setAttribute("type", "warning");
            }

            BaseResponse<List<Category>> responseCategory = categoriesService.getAll();
            if (responseCategory.isSuccess()) {
                request.setAttribute("categories", responseCategory.getData());
            } else {
                request.setAttribute("messages", responseCategory.getMessages());
                request.setAttribute("type", "warning");
            }
        } catch (Exception e) {
            log("Error at loadFormEdit: " + e.toString());
        }
        request.getRequestDispatcher(Const.EDIT_PRODUCT_PAGE).forward(request, response);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
