package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.services.CategoriesService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "EditCategoryController", urlPatterns = {Const.EDIT_CATEGORY_URL})
public class EditCategoryController extends HttpServlet {

    private CategoriesService categoriesService = new CategoriesService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            
            String id = request.getParameter("id");
            String categoryName = request.getParameter("categoryName");
            String description = request.getParameter("description");
            
            String[] statusParams = request.getParameterValues("status");
            String txtStatus = null;
            if (statusParams != null) {
                for (String s : statusParams) {
                    if ("true".equalsIgnoreCase(s)) {
                        txtStatus = "true";
                        break;
                    }
                }
                if (txtStatus == null) {
                    txtStatus = "false";
                }
            }

            // Gọi service để xử lý update
            BaseResponse<HashMap<String, List<String>>> result
                    = categoriesService.update(id, categoryName, description, txtStatus);

            if (result.isSuccess()) {
                String url = RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.ADMIN_CATEGORY_URL,
                        "Category updated successfully!",
                        "success"
                );
                response.sendRedirect(url);
                return;
            } else {
                request.setAttribute("fieldErrors", result.getData());
                request.setAttribute("messages", result.getMessages());
                request.setAttribute("type", "danger");
                request.getRequestDispatcher(Const.ADMIN_CATEGORY_URL).forward(request, response);
            }

        } catch (Exception e) {
            log("EditCategoryController ERROR: " + e.getMessage(), e);
            request.setAttribute("messages", Arrays.asList("Internal server error: " + e.getMessage()));
            request.setAttribute("type", "danger");
            request.getRequestDispatcher(Const.ADMIN_CATEGORY_URL).forward(request, response);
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
