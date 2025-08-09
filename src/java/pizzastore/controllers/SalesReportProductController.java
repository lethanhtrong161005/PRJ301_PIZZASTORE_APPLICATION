

package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pizzastore.dto.response.BaseResponse;
import pizzastore.dto.response.ProductSalesReportResponse;
import pizzastore.services.ProductService;
import pizzastore.utils.Const;

@WebServlet(name="SalesReportProductController", urlPatterns={Const.ADMIN_SALE_REPORT_URL})
public class SalesReportProductController extends HttpServlet {
    
    private ProductService productService = new ProductService();
            
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String action = request.getParameter("action");
        if("SALE_REPORT".equals(action)){
            saleReport(request, response);
        }else{
          request.getRequestDispatcher(Const.SALES_REPORT_PAGE).forward(request, response);  
        }
        
    }
    
    private void saleReport(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException{
        try{
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            
            BaseResponse<ProductSalesReportResponse> baseResponse = productService.getSalesByProduct(startDate, endDate);
            if(baseResponse.isSuccess()){
                request.setAttribute("sale", baseResponse.getData());
            }else{
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "danger");
            }
        }catch(Exception e){
            log("Error at SalesReportProductController: " + e.toString());
        }finally{
            request.getRequestDispatcher(Const.SALES_REPORT_PAGE).forward(request, response);  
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
