package pizzastore.services;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pizzastore.dao.OrderDAO;
import pizzastore.dao.OrderDetailDAO;
import pizzastore.dto.response.BaseResponse;
import pizzastore.dto.response.OrderWithDetails;
import pizzastore.model.Order;
import pizzastore.model.OrderDetail;
import pizzastore.utils.Base64Utils;

public class OrderDetailService implements I_OrderDetailService {

    private OrderDAO orderDAO = new OrderDAO();
    private OrderDetailDAO orderDetailDAO = new OrderDetailDAO();

    @Override
    public BaseResponse<List<OrderWithDetails>> getAllOrdersWithDetails() {
        BaseResponse<List<OrderWithDetails>> response = new BaseResponse<>();
        List<OrderWithDetails> result = new ArrayList<>();

        try {
            List<Order> orders = orderDAO.findAll();

            if (orders == null || orders.isEmpty()) {
                response.setSuccess(false);
                response.addMessage("No orders found.");
                return response;
            }

            for (Order order : orders) {
                List<OrderDetail> details = orderDetailDAO.getOrderDetailsByOrderId(order.getOrderId());

                OrderWithDetails owd = new OrderWithDetails(order, details != null ? details : new ArrayList<>());
                result.add(owd);
            }

            if (result.isEmpty()) {
                response.setSuccess(false);
                response.addMessage("No order details found.");
            } else {
                response.setSuccess(true);
                response.setData(result);
            }

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("An error occurred while retrieving orders: " + e.getMessage());
        }

        return response;
    }

    @Override
    public BaseResponse<List<OrderWithDetails>> searchOrderDetailWithOrderIdOrOrderStatus(String orderID, String status) {
        BaseResponse<List<OrderWithDetails>> response = new BaseResponse<>();
        List<OrderWithDetails> result = new ArrayList<>();

        orderID = Base64Utils.decode(orderID);
        status = Base64Utils.decode(status);

        try {
            Integer parsedOrderId = null;
            if (orderID != null && !orderID.trim().isEmpty()) {
                try {
                    parsedOrderId = Integer.parseInt(orderID.trim());
                } catch (NumberFormatException e) {
                    response.setSuccess(false);
                    response.addMessage("Invalid order ID format.");
                    return response;
                }
            }

            List<OrderDetail> matchedDetails = orderDetailDAO.findByOrderIdOrStatusOrder(parsedOrderId, status);

            if (matchedDetails == null || matchedDetails.isEmpty()) {
                response.setSuccess(false);
                response.addMessage("No matching orders found.");
                return response;
            }

            Map<Integer, List<OrderDetail>> groupedDetails = new LinkedHashMap<>();
            Map<Integer, Order> orderMap = new LinkedHashMap<>();

            for (OrderDetail detail : matchedDetails) {
                int orderId = detail.getOrder().getOrderId();
                if (!groupedDetails.containsKey(orderId)) {
                    groupedDetails.put(orderId, new ArrayList<>());
                }
                groupedDetails.get(orderId).add(detail);

                if (!orderMap.containsKey(orderId)) {
                    orderMap.put(orderId, detail.getOrder());
                }
            }

            for (Integer oid : groupedDetails.keySet()) {
                Order order = orderMap.get(oid);
                List<OrderDetail> details = groupedDetails.get(oid);
                result.add(new OrderWithDetails(order, details));
            }

            response.setSuccess(true);
            response.setData(result);

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("Error occurred during search: " + e.getMessage());
        }

        return response;
    }

    @Override
    public BaseResponse<OrderWithDetails> getOrdersWithDetailsByOrderId(String orderID) {
        BaseResponse<OrderWithDetails> response = new BaseResponse<>();

        try {
            if (orderID == null || orderID.trim().isEmpty()) {
                response.setSuccess(false);
                response.addMessage("Order ID is required.");
                return response;
            }

            int id;
            try {
                id = Integer.parseInt(orderID);
            } catch (NumberFormatException e) {
                response.setSuccess(false);
                response.addMessage("Invalid order ID format.");
                return response;
            }

            Order order = orderDAO.findById(id);
            if (order == null) {
                response.setSuccess(false);
                response.addMessage("Order not found with ID: " + id);
                return response;
            }

            List<OrderDetail> details = orderDetailDAO.getOrderDetailsByOrderId(id);

            OrderWithDetails owd = new OrderWithDetails(order, details != null ? details : new ArrayList<>());

            response.setSuccess(true);
            response.setData(owd);

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("An error occurred while retrieving order: " + e.getMessage());
        }

        return response;
    }

    @Override
    public BaseResponse<List<OrderWithDetails>> getOrdersWithDetailsByAccountId(int accountId) {
        BaseResponse<List<OrderWithDetails>> response = new BaseResponse<>();
        List<OrderWithDetails> result = new ArrayList<>();

        try {
            List<Order> orders = orderDAO.findOrderByAccountId(accountId);

            if (orders == null || orders.isEmpty()) {
                response.setSuccess(false);
                response.addMessage("No orders found for this account.");
                return response;
            }

            for (Order order : orders) {
                List<OrderDetail> details = orderDetailDAO.getOrderDetailsByOrderId(order.getOrderId());
                result.add(new OrderWithDetails(order, details));
            }

            response.setSuccess(true);
            response.setData(result);

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("Error while loading orders: " + e.getMessage());
        }

        return response;
    }

}
