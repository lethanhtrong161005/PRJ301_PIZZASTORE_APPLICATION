package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Supplier;
import pizzastore.services.SupplierService;
import pizzastore.utils.Const;

@WebServlet(name = "SupplierController", urlPatterns = {Const.ADMIN_SUPPLIER_URL})
public class SupplierController extends HttpServlet {

    private SupplierService supplierService = new SupplierService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        if (path.equals(Const.ADMIN_SUPPLIER_URL)) {
            String action = request.getParameter("action");

            if ("SAVE".equalsIgnoreCase(action)) {
                request.getRequestDispatcher(Const.EDIT_SUPPLIER_URL).forward(request, response);
                return;
            } else if ("DELETE".equalsIgnoreCase(action)) {
                request.getRequestDispatcher(Const.DELETE_SUPPLIER_URL).forward(request, response);
                return;
            }
            adminSupplier(request, response);
        }
    }

    private void adminSupplier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            BaseResponse<List<Supplier>> baseResponse = supplierService.getAll();
            if (baseResponse.isSuccess()) {
                request.setAttribute("suppliers", baseResponse.getData());
            } else {
                request.setAttribute("messages", baseResponse.getMessages());
                request.setAttribute("type", "warning");
            }
        } catch (Exception e) {
            request.setAttribute("messages", Arrays.asList("Internal Error: " + e.getMessage()));
            request.setAttribute("type", "danger");
        } finally {
            request.getRequestDispatcher(Const.ADMIN_SUPPLIER_PAGE).forward(request, response);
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
