package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pizzastore.dto.response.BaseResponse;
import pizzastore.services.OrderService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "UpdateOrderController", urlPatterns = {Const.ADMIN_UPDATE_ORDER, Const.ORDER_EDIT_URL, Const.ADMIN_EDIT_ORDER_DETAIL_URL})
public class EditOrderController extends HttpServlet {

    private OrderService orderService = new OrderService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("UPDATE_STATUS".equalsIgnoreCase(action)) {
            updateStatus(request, response, Const.MANAGER_ORDER_URL);
        } else if ("CANCELLED_STATUS".equals(action)) {
            updateStatus(request, response, Const.ORDER_VIEW_URL);
        } else if ("UPDATE_ADDRESS".equals(action)) {
            String path = request.getServletPath();
            if(Const.ORDER_EDIT_URL.equals(path)){
               updateAddress(request, response, Const.ORDER_VIEW_URL); 
            }else if(Const.ADMIN_EDIT_ORDER_DETAIL_URL.equals(path)){
               updateAddress(request, response, Const.MANAGER_ORDER_URL);
            }
        
        }

    }

    private void updateAddress(HttpServletRequest request, HttpServletResponse response, String backUrl)
            throws ServletException, IOException {
        try {
            String newFullAddress = request.getParameter("newFullAddress");
            String status = request.getParameter("status");
            String orderId = request.getParameter("orderId");
            

            BaseResponse<Void> baseResponse = orderService.updateOrder(orderId, status, newFullAddress);
            String mess = String.join(", ", baseResponse.getMessages());
            String type = baseResponse.isSuccess() ? "success" : "danger";

            String url = RedirectUtils.buildRedirectURL(
                    request.getContextPath(),
                    backUrl,
                    mess,
                    type
            );

            response.sendRedirect(url);
        } catch (Exception e) {
            log("UpdateOrderController: " + e.getMessage());
        }
    }

    private void updateStatus(HttpServletRequest request, HttpServletResponse response, String backUrl)
            throws ServletException, IOException {
        try {
            String status = request.getParameter("status");
            String orderId = request.getParameter("orderId");

            BaseResponse<Void> baseResponse = orderService.updateOrder(orderId, status);
            String mess = String.join(", ", baseResponse.getMessages());
            String type = baseResponse.isSuccess() ? "success" : "danger";

            String url = RedirectUtils.buildRedirectURL(
                    request.getContextPath(),
                    backUrl,
                    mess,
                    type
            );

            response.sendRedirect(url);
        } catch (Exception e) {
            log("UpdateOrderController: " + e.getMessage());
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
