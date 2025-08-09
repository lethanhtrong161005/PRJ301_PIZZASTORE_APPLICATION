package pizzastore.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.CartItem;
import pizzastore.model.Product;
import pizzastore.services.ProductService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;
import pizzastore.utils.ShippingUtils;

@WebServlet(name = "OrderPreviewController", urlPatterns = {Const.ORDER_PREVIEW_URL})
public class OrderPreviewController extends HttpServlet {

    private ProductService productService = new ProductService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String[] selectedIds = request.getParameterValues("orderItems");
            if (selectedIds == null || selectedIds.length == 0) {
                String url = RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.VIEW_CART_URL,
                        "No products selected!",
                        "danger");
                response.sendRedirect(url);
                return;
            }

            List<CartItem> selectedItems = new ArrayList<>();
            double total = 0;

            for (String pid : selectedIds) {
                String productIdStr = pid;
                int productId = Integer.parseInt(pid);
                int quantity = Integer.parseInt(request.getParameter("quantity_" + pid));

                BaseResponse<Product> baseResponse = productService.getById(productIdStr);
                Product p = baseResponse.getData();

                if (p == null || !p.isStatus()) {
                    String url = RedirectUtils.buildRedirectURL(
                            request.getContextPath(),
                            Const.VIEW_CART_URL,
                            "Some selected products are no longer available!",
                            "danger");
                    response.sendRedirect(url);
                    return;
                }

                CartItem item = new CartItem();
                item.setQuantity(quantity);
                item.setProduct(p);

                total += p.getUnitPrice() * quantity;
                selectedItems.add(item);
            }

            double freight = ShippingUtils.calculateFreight(total);
            double grandTotal = total + freight;

            request.setAttribute("selectedItems", selectedItems);
            request.setAttribute("total", total);
            request.setAttribute("freight", freight);
            request.setAttribute("grandTotal", grandTotal);

            request.getRequestDispatcher(Const.ORDER_PREVIEW_PAGE).forward(request, response);

        } catch (Exception e) {
            log("Error at OrderPreviewController: " + e.getMessage(), e);
            String url = RedirectUtils.buildRedirectURL(
                    request.getContextPath(),
                    Const.VIEW_CART_URL,
                    "System error while processing your order.",
                    "danger");
            response.sendRedirect(url);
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
