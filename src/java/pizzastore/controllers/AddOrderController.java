package pizzastore.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Account;
import pizzastore.model.Cart;
import pizzastore.model.CartItem;
import pizzastore.model.Order;
import pizzastore.model.Product;
import pizzastore.model.enums.OrderStatus;
import pizzastore.services.OrderService;
import pizzastore.services.ProductService;
import pizzastore.utils.Const;
import pizzastore.utils.RedirectUtils;
import pizzastore.utils.ShippingUtils;

@WebServlet(name = "AddOrderController", urlPatterns = {Const.ORDER_SUBMIT_URL})
public class AddOrderController extends HttpServlet {

    private ProductService productService = new ProductService();
    private OrderService orderService = new OrderService();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String[] productIds = request.getParameterValues("productIds");
            if (productIds == null || productIds.length == 0) {
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.VIEW_CART_URL,
                        "No items to order.",
                        "danger"));
                return;
            }

            HttpSession session = request.getSession(false);
            Account acc = (Account) session.getAttribute("account");
            if (acc == null) {
                response.sendRedirect(request.getContextPath() + Const.LOGIN_URL);
                return;
            }

            List<CartItem> items = new ArrayList<>();
            double total = 0;

            for (String pidStr : productIds) {
                int pid = Integer.parseInt(pidStr);
                int qty = Integer.parseInt(request.getParameter("quantity_" + pid));

                Product p = productService.getById(pidStr.trim()).getData();
                if (p == null || !p.isStatus()) {
                    response.sendRedirect(RedirectUtils.buildRedirectURL(
                            request.getContextPath(),
                            Const.VIEW_CART_URL,
                            "Product with ID " + pid + " is not available.",
                            "danger"));
                    return;
                }

                CartItem item = new CartItem();
                item.setProduct(p);
                item.setQuantity(qty);
                items.add(item);

                total += p.getUnitPrice() * qty;
            }

            double freight = ShippingUtils.calculateFreight(total);
            double grandTotal = total + freight;

            String requiredDateStr = request.getParameter("requiredDate");
            if(requiredDateStr == null || requiredDateStr.isEmpty()){
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.VIEW_CART_URL,
                        "Required date is required !",
                        "danger"));
                return;
            }
            LocalDateTime requiredDate = null;
            if (requiredDateStr != null && !requiredDateStr.isEmpty()) {
                requiredDate = LocalDate.parse(requiredDateStr).atStartOfDay();
            }
            
            String shipAddress = request.getParameter("shipAddress");
            if(shipAddress == null || shipAddress.isEmpty()){
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.VIEW_CART_URL,
                        "Shipping address is required !",
                        "danger"));
                return;
            }

            Order order = new Order();
            order.setAccount(acc);
            order.setOrderDate(LocalDateTime.now());
            order.setRequiredDate(requiredDate);
            order.setFreight(freight);
            order.setShipAddress(shipAddress.trim());
            order.setStatus(OrderStatus.PENDING);
            order.setCreatedAt(LocalDateTime.now());
            order.setUpdatedAt(LocalDateTime.now());

            BaseResponse<Void> result = orderService.createOrder(order, items);

            if (result.isSuccess()) {
                String cartKey = "cart_" + acc.getAccountId();
                Cart cart = (Cart) session.getAttribute(cartKey);
                if (cart != null) {
                    for (CartItem orderedItem : items) {
                        String productId = String.valueOf(orderedItem.getProduct().getProductId());
                        cart.remove(productId);
                    }
                    session.setAttribute(cartKey, cart);
                    session.setAttribute("cartItemCount", cart.size());

                }
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        "/home",
                        result.getMessages(),
                        "success"));
            } else {
                response.sendRedirect(RedirectUtils.buildRedirectURL(
                        request.getContextPath(),
                        Const.VIEW_CART_URL,
                        result.getMessages(),
                        "danger"));
            }

        } catch (Exception e) {
            log("Error at AddOrderController: " + e.toString());
            response.sendRedirect(RedirectUtils.buildRedirectURL(
                    request.getContextPath(),
                    Const.VIEW_CART_URL,
                    "System error while placing order.",
                    "danger"));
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
