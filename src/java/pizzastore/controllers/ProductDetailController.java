package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Product;
import pizzastore.services.ProductService;
import pizzastore.utils.Base64Utils;
import pizzastore.utils.Const;

@WebServlet(name = "ProductDetailController", urlPatterns = {Const.PRODUCT_DETAIL_URL})
public class ProductDetailController extends HttpServlet {
    
    private ProductService productService = new ProductService();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try{
            String encodedId = request.getParameter("id");
            String txtId = Base64Utils.decode(encodedId);
            BaseResponse<Product> baseResponse = productService.getById(txtId);
            if(baseResponse.isSuccess()){
                request.setAttribute("product", baseResponse.getData());
            }else{
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "warning");
            }
        }catch(Exception e){
            log("Error at ProductDetailController : " + e.toString());
        }finally{
            request.getRequestDispatcher(Const.PRODUCT_DETAIL_PAGE).forward(request, response);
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
