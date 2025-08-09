package pizzastore.services;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;
import pizzastore.dao.AccountDAO;
import pizzastore.dao.OrderDAO;
import pizzastore.dao.OrderDetailDAO;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Account;
import pizzastore.model.CartItem;
import pizzastore.model.Order;
import pizzastore.model.enums.OrderStatus;
import pizzastore.utils.Const;
import pizzastore.utils.DBUtils;
import pizzastore.utils.EmailUtils;
import pizzastore.utils.FileUtils;

public class OrderService implements I_OrderService {

    private OrderDAO orderDAO = new OrderDAO();
    private OrderDetailDAO orderDetailDAO = new OrderDetailDAO();
    private AccountDAO accountDAO = new AccountDAO();

    @Override
    public BaseResponse<Void> createOrder(Order order, List<CartItem> items) {
        BaseResponse<Void> response = new BaseResponse<>();

        try ( Connection conn = DBUtils.getConnection()) {
            conn.setAutoCommit(false);
            int orderId = orderDAO.addOrderAndReturnId(order, conn);
            if (orderId <= 0) {
                conn.rollback();
                response.setSuccess(false);
                response.addMessage("Failed to create order.");
                return response;
            }

            boolean detailInserted = orderDetailDAO.addOrderDetails(orderId, items, conn);
            if (!detailInserted) {
                conn.rollback();
                response.setSuccess(false);
                response.addMessage("Failed to insert order details.");
                return response;
            }

            conn.commit();
            response.setSuccess(true);
            response.addMessage("Order placed successfully.");

            try {
                String template = FileUtils.readHtmlTemplate(Const.TEMPLATES_CREATE_ORDER_EMAIL_PATH);

                StringBuilder itemRows = new StringBuilder();
                double total = 0;
                for (CartItem item : items) {
                    double subtotal = item.getProduct().getUnitPrice() * item.getQuantity();
                    total += subtotal;
                    itemRows.append("<tr>")
                            .append("<td>").append(item.getProduct().getProductName()).append("</td>")
                            .append("<td>").append(String.format("%,.0f VNĐ", item.getProduct().getUnitPrice())).append("</td>")
                            .append("<td>").append(item.getQuantity()).append("</td>")
                            .append("<td>").append(String.format("%,.0f VNĐ", subtotal)).append("</td>")
                            .append("</tr>");
                }

                String content = template
                        .replace("${fullName}", order.getAccount().getFullName())
                        .replace("${orderId}", String.valueOf(orderId))
                        .replace("${orderDate}", order.getOrderDate().toString())
                        .replace("${orderStatus}", order.getStatus().name())
                        .replace("${shipAddress}", order.getShipAddress())
                        .replace("${items}", itemRows.toString())
                        .replace("${freight}", String.format("%,.0f VNĐ", order.getFreight()))
                        .replace("${total}", String.format("%,.0f VNĐ", total + order.getFreight()));

                EmailUtils.sendHtmlEmail(order.getAccount().getEmail(), "PizzaStore - Order Confirmation", content);

            } catch (Exception ex) {
                System.err.println("Email sending failed: " + ex.getMessage());
            }

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("Error: " + e.getMessage());
        }

        return response;
    }

    @Override
    public BaseResponse<Void> updateOrder(String orderId, String status) {
        BaseResponse<Void> response = new BaseResponse<>();

        if (orderId == null || orderId.trim().isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Update Order Failed !");
            return response;
        }

        Order old = orderDAO.findById(Integer.parseInt(orderId.trim()));
        if (old == null) {
            response.setSuccess(false);
            response.addMessage("Cannot found order !");
            return response;
        }

        boolean isShippingUpdate = false;

        if (status != null && !status.trim().isEmpty()) {
            status = status.trim();
            old.setStatus(status);

            if ("Shipped".equalsIgnoreCase(status) && old.getShippedDate() == null) {
                LocalDateTime now = LocalDateTime.now();
                LocalDateTime requiredDate = old.getRequiredDate();

                if (requiredDate != null && now.isBefore(requiredDate)) {
                    old.setShippedDate(requiredDate);
                } else {
                    old.setShippedDate(now);
                }

                isShippingUpdate = true;
            }
        }

        boolean check = orderDAO.updateOrder(old);
        if (check) {
            response.setSuccess(true);
            response.addMessage("Update Order Success !");

            if (isShippingUpdate) {
                try {
                    Account customer = accountDAO.findByUserName(old.getAccount().getUserName());
                    String template = FileUtils.readHtmlTemplate(Const.TEMPLATES_SHIPPED_ORDER_EMAIL_PATH);

                    template = template.replace("${orderId}", String.valueOf(old.getOrderId()))
                            .replace("${customerName}", customer.getFullName())
                            .replace("${shippingAddress}", old.getShipAddress())
                            .replace("${deliveryDate}", old.getShippedDate().toLocalDate().toString());

                    EmailUtils.sendHtmlEmail(
                            customer.getEmail(),
                            "Your PizzaStore Order Has Shipped!",
                            template
                    );
                } catch (Exception e) {
                    System.err.println("Failed to send shipped email: " + e.getMessage());
                }
            }

        } else {
            response.setSuccess(false);
            response.addMessage("Update Order Failed !");
        }

        return response;
    }

    @Override
    public BaseResponse<Void> updateOrder(String orderId, String status, String newAddress) {
        BaseResponse<Void> response = new BaseResponse<>();
        if (orderId == null || orderId.trim().isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Update Order Failed !");
            return response;
        }

        Order old = orderDAO.findById(Integer.parseInt(orderId.trim()));
        if (old == null) {
            response.setSuccess(false);
            response.addMessage("Cannot found order !");
            return response;
        }
        
        if(!old.getStatus().equals(OrderStatus.valueOf(status))){
            response.setSuccess(false);
            response.addMessage("Cannot update order  !");
            return response;
        }
        
        if(newAddress != null && !newAddress.isEmpty()){
            old.setShipAddress(newAddress);
        }
        
        boolean check = orderDAO.updateOrder(old);
        if(check){
            response.setSuccess(true);
            response.addMessage("Update Order Success !");
        }else{
            response.setSuccess(false);
            response.addMessage("Update Order Failed !");
        }
        return response;
    }

}
