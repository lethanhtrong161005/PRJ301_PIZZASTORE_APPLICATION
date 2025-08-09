package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Category;
import pizzastore.model.Product;
import pizzastore.services.CategoriesService;
import pizzastore.services.ProductService;
import pizzastore.utils.Const;

@WebServlet(name = "CategoryController", urlPatterns = {Const.ADMIN_CATEGORY_URL, Const.CATEGORY_URL})
public class CategoryController extends HttpServlet {

    private CategoriesService categoriesService = new CategoriesService();
     private ProductService productService = new ProductService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        if (path.endsWith(Const.ADMIN_CATEGORY_URL)) {
            String action = request.getParameter("action");

            if ("SAVE".equalsIgnoreCase(action)) {
                request.getRequestDispatcher(Const.EDIT_CATEGORY_URL).forward(request, response);
                return;
            } else if ("DELETE".equalsIgnoreCase(action)) {
                request.getRequestDispatcher(Const.DELETE_CATEGORY_URL).forward(request, response);
                return;
            }

            adminCategory(request, response);
        }else if(Const.CATEGORY_URL.endsWith(path)){
            try{
                String categoryId = request.getParameter("categoryId");
                BaseResponse<List<Product>> baseResponse = productService.getProductWithCategoryId(categoryId);
                if(baseResponse.isSuccess()){
                    request.setAttribute("products", baseResponse.getData());
                }else{
                    request.setAttribute("messages", baseResponse.getMessages());
                    request.setAttribute("type", "danger");
                }
                
            }catch(Exception e){
                log("Error at CategoryController: " + e.getMessage());
            }finally{
                request.getRequestDispatcher(Const.CATEGORY_PAGE).forward(request, response);
            }
        }

    }

    private void adminCategory(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            BaseResponse<List<Category>> baseResponse = categoriesService.getAll();
            if (baseResponse.isSuccess()) {
                request.setAttribute("categories", baseResponse.getData());
            } else {
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "warning");
            }
        } catch (Exception e) {
            request.setAttribute("messages", Arrays.asList("Internal Error: " + e.getMessage()));
            request.setAttribute("type", "danger");
        } finally {
            request.getRequestDispatcher(Const.ADMIN_CATEGORY_PAGE).forward(request, response);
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
