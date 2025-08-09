package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.services.SupplierService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "AddSupplierController", urlPatterns = {Const.ADD_SUPPLIER_URL})
public class AddSupplierController extends HttpServlet {
    
    private SupplierService supplierService = new SupplierService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String companyName = request.getParameter("companyName");
            String address = request.getParameter("address");
            String phone = request.getParameter("phone");
            String status = request.getParameter("status");

            BaseResponse<HashMap<String, List<String>>> result
                    = supplierService.add(companyName, address, phone, status);

            if (result.isSuccess()) {
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.ADMIN_SUPPLIER_URL,
                        "Supplier added successfully!",
                        "success"
                ));
                return;
            } else {
                request.setAttribute("fieldErrors", result.getData());
                request.setAttribute("messages", result.getMessages());
                request.setAttribute("type", "danger");

                request.setAttribute("companyName", companyName);
                request.setAttribute("address", address);
                request.setAttribute("phone", phone);
                request.setAttribute("status", status);

                request.getRequestDispatcher(Const.ADMIN_SUPPLIER_URL).forward(request, response);
            }
        } catch (Exception e) {
            log("AddSupplierController ERROR: " + e.getMessage(), e);
            request.setAttribute("messages", java.util.Arrays.asList("Internal server error: " + e.getMessage()));
            request.setAttribute("type", "danger");
            request.getRequestDispatcher(Const.ADMIN_SUPPLIER_URL).forward(request, response);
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
