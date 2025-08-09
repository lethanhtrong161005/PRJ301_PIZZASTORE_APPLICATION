/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.dto.response.OrderWithDetails;
import pizzastore.services.OrderDetailService;
import pizzastore.utils.Base64Utils;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "ViewOrderDetailController", urlPatterns = {Const.ADMIN_VIEW_ORDER_DETAIL_URL, Const.ORDER_VIEW_DETAIL_URL})
public class ViewOrderDetailController extends HttpServlet {

    private OrderDetailService orderDetailService = new OrderDetailService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String encodeAction = request.getParameter("action");
        String action = Base64Utils.decode(encodeAction);
        if("ADMIN".equals(action)){
            loadOrderDetail(request, response, Const.ADMIN_ORDER_DETAIL_PAGE, Const.MANAGER_ORDER_URL);
        }else if("USER".equals(action)){
            loadOrderDetail(request, response, Const.ORDER_VIEW_DETAIL_PAGE, Const.ORDER_VIEW_URL);
        }
    }

    private void loadOrderDetail(HttpServletRequest request, HttpServletResponse response,
            String page, String urlBack)
            throws ServletException, IOException {
        try {

            String encodeId = request.getParameter("id");

            String id = Base64Utils.decode(encodeId);

            BaseResponse<OrderWithDetails> baseResponse = orderDetailService.getOrdersWithDetailsByOrderId(id);

            if (!baseResponse.isSuccess()) {
                String url = RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        urlBack,
                        String.join(", ", baseResponse.getMessages()),
                        "danger"
                );
                response.sendRedirect(url);
                return;
            }

            request.setAttribute("od", baseResponse.getData());
            request.getRequestDispatcher(page).forward(request, response);

        } catch (Exception e) {
            log("Error at ViewOrderDetailController: " + e.toString());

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
