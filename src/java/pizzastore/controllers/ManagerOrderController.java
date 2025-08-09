package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.dto.response.OrderWithDetails;
import pizzastore.model.Account;
import pizzastore.model.OrderDetail;
import pizzastore.services.OrderDetailService;
import pizzastore.utils.Const;

@WebServlet(name = "ManagerOrderController", urlPatterns = {Const.MANAGER_ORDER_URL, Const.ORDER_VIEW_URL})
public class ManagerOrderController extends HttpServlet {

    private OrderDetailService orderDetailService = new OrderDetailService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        if (Const.MANAGER_ORDER_URL.equals(path)) {
            loadAllByAdmin(request, response);
        } else if (Const.ORDER_VIEW_URL.equals(path)) {
            loadAllByUser(request, response);
        }

    }

    private void loadAllByUser(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();
            Account ac = (Account) session.getAttribute("account");

            BaseResponse<List<OrderWithDetails>> baseResponse = orderDetailService.getOrdersWithDetailsByAccountId(ac.getAccountId());
            if (baseResponse.isSuccess()) {
                request.setAttribute("od", baseResponse.getData());
            } else {
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "danger");
            }

        } catch (Exception e) {
            log("Error at ManagerOrderController: " + e.getMessage());
        } finally {
            request.getRequestDispatcher(Const.ORDER_VIEW_PAGE).forward(request, response);
        }
    }

    private void loadAllByAdmin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            BaseResponse<List<OrderWithDetails>> baseResponse = orderDetailService.getAllOrdersWithDetails();
            if (baseResponse.isSuccess()) {
                request.setAttribute("od", baseResponse.getData());
            } else {
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "warning");
            }
        } catch (Exception e) {
            log("Error at ManagerOrderController: " + e.getMessage());
        } finally {
            request.getRequestDispatcher(Const.MANAGER_ORDER_PAGE).forward(request, response);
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
