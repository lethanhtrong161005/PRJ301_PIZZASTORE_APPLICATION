
package pizzastore.controllers;

import java.io.IOException;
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

@WebServlet(name="SearchOrderController", urlPatterns={Const.ADMIN_SEARCH_ORDER})
public class SearchOrderController extends HttpServlet {
    
    private OrderDetailService orderDetailService = new OrderDetailService();
   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
       try{
           String orderId = request.getParameter("orderId");
           String status = request.getParameter("status");
           
            BaseResponse<List<OrderWithDetails>> baseResponse = orderDetailService.searchOrderDetailWithOrderIdOrOrderStatus(orderId, status);
            if(baseResponse.isSuccess()){
                request.setAttribute("od", baseResponse.getData());
            }else{
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "warning");
            } 
            request.setAttribute("orderId", Base64Utils.decode(orderId));
            request.setAttribute("status", Base64Utils.decode(status));
       }catch(Exception e){
           log("Error at SearchOrderController:" + e.toString());
           
       }finally{
           request.getRequestDispatcher(Const.MANAGER_ORDER_PAGE).forward(request, response);
       }
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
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
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
