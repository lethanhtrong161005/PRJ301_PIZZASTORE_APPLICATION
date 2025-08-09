package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Account;
import pizzastore.services.LoginService;
import pizzastore.utils.Const;

@WebServlet(name = "LoginController", urlPatterns = {Const.LOGIN_URL})
public class LoginController extends HttpServlet {

    private LoginService loginService = new LoginService();
    private final int AD = 1;
    private final int US = 2;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String method = request.getMethod();
        if ("GET".equalsIgnoreCase(method)) {
            request.getRequestDispatcher(Const.LOGIN_PAGE).forward(request, response);
        } else if ("POST".equalsIgnoreCase(method)) {
            try {
                String username = request.getParameter("txtUserName");
                String password = request.getParameter("txtPassword");

                BaseResponse<Account> result = loginService.login(username, password);

                if (result.isSuccess()) {
                    Account account = result.getData();
                    HttpSession session = request.getSession();
                    session.setAttribute("account", account);

                    switch (account.getType()) {
                        case AD:
                            response.sendRedirect(request.getContextPath() + Const.ADMIN_URL);
                            return;
                        case US:
                            response.sendRedirect(request.getContextPath() + Const.HOME_URL);
                            return;
                        default:
                            break;
                    }
                }

                request.setAttribute("messages", result.getMessages());
                request.setAttribute("type", "danger");
                request.getRequestDispatcher(Const.LOGIN_PAGE).forward(request, response);

            } catch (Exception e) {
                log("Error at LoginController: " + e.getMessage());
                request.setAttribute("messages", java.util.Arrays.asList("Internal Server Error"));
                request.setAttribute("type", "danger");
                request.getRequestDispatcher(Const.LOGIN_PAGE).forward(request, response);
            }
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
