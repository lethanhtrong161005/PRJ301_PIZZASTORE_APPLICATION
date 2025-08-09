package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pizzastore.dto.response.BaseResponse;
import pizzastore.services.CategoriesService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "DeleteCategoryController", urlPatterns = {Const.DELETE_CATEGORY_URL})
public class DeleteCategoryController extends HttpServlet {

    private CategoriesService categoriesService = new CategoriesService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");


        BaseResponse<Void> result = categoriesService.delete(idStr);

        // Tạo URL redirect có kèm thông báo
        String redirectURL = RedirectUtils.buildRedirectURL(
                request.getContextPath(),
                Const.ADMIN_CATEGORY_URL,
                result.getMessages().get(0),
                result.isSuccess() ? "success" : "danger"
        );

        response.sendRedirect(redirectURL);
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
