<%@page contentType="text/html" pageEncoding="UTF-8"%><!DOCTYPE html>
<%@ page import="java.util.List" %>
<%@ page import="pizzastore.model.Product" %>
<%@ page import="pizzastore.model.Category" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.model.Supplier" %>
<%@ page import="pizzastore.model.Order" %>
<%@ page import="pizzastore.model.OrderDetail" %>
<%@ page import="pizzastore.model.Account" %>
<%@ page import="pizzastore.dto.response.OrderWithDetails" %>
<%@ page import="pizzastore.utils.Base64Utils" %>
<%@ page import="pizzastore.model.enums.OrderStatus" %>
<jsp:include page="/message.jsp" />
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>My Orders - PizzaStore</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>

        <jsp:include page="/header.jsp" />

        <!-- Main Content -->
        <div class="container mt-5">
            <h2 class="mb-4"><i class="fas fa-list me-2"></i>My Orders</h2>
            <table class="table table-bordered align-middle">
                <thead class="table-light">
                    <tr>
                        <th>STT</th>
                        <th>Order ID</th>
                        <th>Date</th>
                        <th>Status</th>
                        <th>Total</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        int count = 1;
                        List<OrderWithDetails> ordersWithDetails = (List<OrderWithDetails>) request.getAttribute("od");
                        if (ordersWithDetails != null && !ordersWithDetails.isEmpty()) {
                            for (OrderWithDetails owd : ordersWithDetails) {
                                Order order = owd.getOrder();
                    %>
                    <tr>
                        <td><%=count++%></td>
                        <td>#<%= order.getOrderId() %></td>
                        <td><%= order.getOrderDate() != null ? order.getOrderDate().toLocalDate() : "" %></td>
                        <td>
                            <%
                                String status = order.getStatus() != null ? order.getStatus().name() : "UNKNOWN";
                                String badgeClass;
                                switch (status.toUpperCase()) {
                                    case "PENDING":
                                        badgeClass = "bg-secondary";
                                        break;
                                    case "CONFIRMED":
                                        badgeClass = "bg-info";
                                        break;
                                    case "SHIPPED":
                                        badgeClass = "bg-primary";
                                        break;
                                    case "DELIVERED":
                                        badgeClass = "bg-success";
                                        break;
                                    case "CANCELLED":
                                        badgeClass = "bg-danger";
                                        break;
                                    case "FAILED":
                                        badgeClass = "bg-dark";
                                        break;
                                    default:
                                        badgeClass = "bg-warning text-dark";
                                        break;
                                }
                            %>
                            <span class="badge <%= badgeClass %>"><%= status %></span>
                        </td>
                        <td><%= String.format("%,.0f", owd.getTotal()) %>₫</td>
                        <td>
                            <form action="<%= request.getContextPath() %><%= Const.ORDER_VIEW_DETAIL_URL %>" method="GET" style="margin: 0;">
                                <input type="hidden" name="id" value="<%= Base64Utils.encode(String.valueOf(order.getOrderId())) %>">
                                <button name="action" value="<%=Base64Utils.encode("USER")%>" type="submit" class="btn btn-primary btn-sm">
                                    View
                                </button>
                            </form>
                        </td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="5" class="text-center text-danger">You have no orders yet.</td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>

            <div style="height:40px;"></div>
        </div>

        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/js/all.min.js"></script>
    </body>
</html> 
