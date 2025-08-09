package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pizzastore.dto.response.BaseResponse;
import pizzastore.services.SupplierService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;

@WebServlet(name = "EditSupplierController", urlPatterns = {Const.EDIT_SUPPLIER_URL})
public class EditSupplierController extends HttpServlet {

    private SupplierService supplierService = new SupplierService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String supplierId = request.getParameter("id");
            String companyName = request.getParameter("companyName");
            String address = request.getParameter("address");
            String phone = request.getParameter("phone");

            String[] statusParams = request.getParameterValues("status");
            String txtStatus = "false";
            if (statusParams != null) {
                for (String s : statusParams) {
                    if ("true".equalsIgnoreCase(s)) {
                        txtStatus = "true";
                        break;
                    }
                }
            }
            System.out.println("status: " + txtStatus);

            BaseResponse<Void> result = supplierService.update(
                    supplierId, companyName, address, phone, txtStatus
            );

            if (result.isSuccess()) {
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.ADMIN_SUPPLIER_URL,
                        result.getMessages(),
                        "success"
                ));
            } else {
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.ADMIN_SUPPLIER_URL,
                        result.getMessages(),
                        "danger"
                ));
            }
        } catch (Exception e) {
            response.sendRedirect(RedirectUtils.buildRedirectURL(
                    request.getContextPath(),
                    Const.ADMIN_SUPPLIER_URL,
                    "Internal Server Error: " + e.getMessage(),
                    "danger"
            ));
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
