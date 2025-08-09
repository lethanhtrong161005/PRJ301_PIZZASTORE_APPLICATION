package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Category;
import pizzastore.model.Supplier;
import pizzastore.services.CategoriesService;
import pizzastore.services.ProductService;
import pizzastore.services.SupplierService;
import pizzastore.utils.Base64Utils;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "CreateProductController", urlPatterns = {Const.CREATE_PRODUCT_URL})
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class CreateProductController extends HttpServlet {

    private CategoriesService categoriesService = new CategoriesService();
    private SupplierService supplierService = new SupplierService();
    private ProductService productService = new ProductService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String encodedAction = request.getParameter("action");
        String action = Base64Utils.decode(encodedAction);
        
        if ("SHOW".equalsIgnoreCase(action)) {
            loadFromCreate(request, response);
        } else if ("CREATE".equalsIgnoreCase(action)) {
            create(request, response);
        }
        
    }

    private void loadFromCreate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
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
            log("Error at loadFromCreate in CreateProductController: " + e.toString());
        }
        request.getRequestDispatcher(Const.CREATE_PRODUCT_PAGE).forward(request, response);

    }

    private void create(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String productName = request.getParameter("productName");
            String supplierIdStr = request.getParameter("supplierId");
            String categoryIdStr = request.getParameter("categoryId");
            String quantityPerUnit = request.getParameter("quantityPerUnit");
            String unitPriceStr = request.getParameter("unitPrice");
            String description = request.getParameter("description");
            String isPizzaOfTheWeekStr = request.getParameter("isPizzaOfTheWeek");
            Part productImage = request.getPart("productImage");

            String imageUploadPath = Const.IMAGE_UPLOAD_DIR;

            BaseResponse<HashMap<String, List<String>>> result = productService.insert(
                    productName,
                    supplierIdStr,
                    categoryIdStr,
                    quantityPerUnit,
                    unitPriceStr,
                    productImage,
                    description,
                    isPizzaOfTheWeekStr,
                    imageUploadPath
            );

            if (result.isSuccess()) {
                String url = RedirectUtils.
                        buildRedirectURL(
                                request.getContextPath(),
                                Const.ADMIN_URL,
                                "Product created successfully !",
                                "success");
                response.sendRedirect(url);
                return;
            } else {

                request.setAttribute("productName", productName);
                request.setAttribute("supplierId", supplierIdStr);
                request.setAttribute("categoryId", categoryIdStr);
                request.setAttribute("quantityPerUnit", quantityPerUnit);
                request.setAttribute("unitPrice", unitPriceStr);
                request.setAttribute("description", description);
                request.setAttribute("isPizzaOfTheWeek", isPizzaOfTheWeekStr);

                request.setAttribute("fieldErrors", result.getData());
                request.setAttribute("messages", result.getMessages());
                request.setAttribute("type", "danger");

                loadFromCreate(request, response);
            }

        } catch (Exception e) {
            log("CreateProductController ERROR: " + e.getMessage());
            request.setAttribute("messages", java.util.Arrays.asList("Internal server error: " + e.getMessage()));
            request.setAttribute("type", "danger");
            loadFromCreate(request, response);
        }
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
