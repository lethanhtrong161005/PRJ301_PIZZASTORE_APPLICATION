/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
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
import pizzastore.model.Cart;
import pizzastore.services.CartService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "EditCartController", urlPatterns = {Const.EDIT_CART_URL})
public class EditCartController extends HttpServlet {

    private CartService cartService = new CartService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String productId = request.getParameter("productId");
            String quantityStr = request.getParameter("quantity");

            HttpSession session = request.getSession();
            Account acc = (Account) session.getAttribute("account");
            if (acc == null) {
                response.sendRedirect(request.getContextPath() + Const.LOGIN_URL);
                return;
            }
            String userIdKey = "cart_" + acc.getAccountId();
            Cart cart = (Cart) session.getAttribute(userIdKey);
            BaseResponse<Cart> result = cartService.editCart(productId, quantityStr, cart);

            String message = String.join(", ", result.getMessages());
            String type = result.isSuccess() ? "success" : "danger";

            if (result.isSuccess()) {
                session.setAttribute(userIdKey, result.getData());
                session.setAttribute("cartItemCount", result.getData().size());
            }

            String url = RedirectUtils.buildRedirectURL(request.getContextPath(), Const.VIEW_CART_URL, message, type);
            response.sendRedirect(url);
        } catch (Exception e) {
            log("Error at EditCartControllerL: " + e.toString());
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
