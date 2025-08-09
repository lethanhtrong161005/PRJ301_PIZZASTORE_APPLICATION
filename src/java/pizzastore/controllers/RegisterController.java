package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.services.AccountService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "RegisterController", urlPatterns = {Const.REGISTER_ACCOUNT_URL})
public class RegisterController extends HttpServlet {

    private AccountService accountService = new AccountService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("REGISTER".equalsIgnoreCase(action)) {
            register(request, response);
        }else{
            request.getRequestDispatcher(Const.REGISTER_PAGE).forward(request, response);
        }
    }

    private void register(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String userName = request.getParameter("txtUserName");
            String password = request.getParameter("txtPassword");
            String fullName = request.getParameter("txtFullName");
            String email = request.getParameter("txtEmail");
            String phone = request.getParameter("txtPhone");
            String address = request.getParameter("txtAddress");

            BaseResponse<HashMap<String, List<String>>> result
                    = accountService.register(userName, password, fullName, email, phone, address);

            if (!result.isSuccess()) {
                request.setAttribute("fieldErrors", result.getData());
                request.setAttribute("messages", result.getMessages());
                request.setAttribute("oldUserName", userName);
                request.setAttribute("oldFullName", fullName);
                request.setAttribute("oldEmail", email);
                request.setAttribute("oldPhone", phone);
                request.setAttribute("oldAddress", address);
                request.getRequestDispatcher(Const.REGISTER_PAGE).forward(request, response);
                return;
            }

            String url = RedirectUtils.buildRedirectURL(request.getContextPath(), Const.LOGIN_URL, "Register successfully! You can now login.", "success");
            response.sendRedirect(url);
        } catch (Exception e) {
            log("Error at register in RegisterController: " + e.toString());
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
