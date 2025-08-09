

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
import pizzastore.model.Product;
import pizzastore.services.ProductService;
import pizzastore.utils.Const;

@WebServlet(name="SearchController", urlPatterns={Const.HOME_SEARCH_URL})
public class SearchController extends HttpServlet {
   
    private ProductService productService = new ProductService();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        try{
            String name = request.getParameter("name");
            String minPriceStr = request.getParameter("minPrice");
            String maxPriceStr = request.getParameter("maxPrice");
            
            BaseResponse<List<Product>> baseResponse = productService.searchProducts(name, minPriceStr, maxPriceStr);
       
            if(baseResponse.isSuccess()){
                request.setAttribute("products", baseResponse.getData());
            }else{
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "danger");
            }
            
        }catch(Exception e){
            log("Error at SearchController" + e.toString());
        }finally{
            request.getRequestDispatcher(Const.HOME_PAGE).forward(request, response);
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
