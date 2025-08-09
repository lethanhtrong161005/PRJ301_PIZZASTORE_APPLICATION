<%@page contentType="text/html" pageEncoding="UTF-8"%>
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
<jsp:include page="/message.jsp" />
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Order Detail - PizzaStore Admin</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/admin-orders.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="/header.jsp" />
        <!-- Main Content -->
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <h1 class="mt-4 mb-4"><i class="fas fa-clipboard-list me-2"></i>Order Management</h1>

                <!-- Search and Filter Section -->
                <div class="card mb-4">
                    <div class="card-body">
                        <form method="GET" action="<%= request.getContextPath() %><%= Const.ADMIN_SEARCH_ORDER %>" 
                              class="row g-3" onsubmit="return encodeSearchOrderForm();">
                            <div class="col-md-4">
                                <label for="orderId" class="form-label">Search by Order ID</label>
                                <input type="text" class="form-control" id="orderId" placeholder="Enter Order ID"
                                       value="<%= (String)request.getAttribute("orderId") != null ? (String)request.getAttribute("orderId") : "" %>">
                                <input type="hidden" id="encodedOrderId" name="orderId">
                            </div>

                            <div class="col-md-4">
                                <label for="statusFilter" class="form-label">Filter by Status</label>
                                <select class="form-select" id="statusFilter">
                                    <option value="">All Status</option>
                                    <option value="PENDING" <%= "PENDING".equalsIgnoreCase((String)request.getAttribute("status")) ? "selected" : "" %>>Pending</option>
                                    <option value="CONFIRMED" <%= "CONFIRMED".equalsIgnoreCase((String)request.getAttribute("status")) ? "selected" : "" %>>Confirmed</option>
                                    <option value="SHIPPED" <%= "SHIPPED".equalsIgnoreCase((String)request.getAttribute("status")) ? "selected" : "" %>>Shipped</option>
                                    <option value="DELIVERED" <%= "DELIVERED".equalsIgnoreCase((String)request.getAttribute("status")) ? "selected" : "" %>>Delivered</option>
                                    <option value="CANCELLED" <%= "CANCELLED".equalsIgnoreCase((String)request.getAttribute("status")) ? "selected" : "" %>>Cancelled</option>
                                    <option value="FAILED" <%= "FAILED".equalsIgnoreCase((String)request.getAttribute("status")) ? "selected" : "" %>>Failed</option>
                                </select>
                                <input type="hidden" id="encodedStatus" name="status">
                            </div>

                            <div class="col-md-4 d-flex align-items-end">
                                <button type="submit" class="btn btn-primary me-2">
                                    <i class="fas fa-search me-2"></i>Search
                                </button>
                                <button type="reset" class="btn btn-secondary">
                                    <i class="fas fa-undo me-2"></i>Reset
                                </button>
                            </div>
                        </form>
                    </div>
                </div>

                <!-- Orders Table -->
                <div class="table-responsive">
                    <table class="table table-hover align-middle" id="ordersTable">
                        <thead class="table-dark">
                            <tr>
                                <th>Order ID</th>
                                <th>Customer</th>
                                <th>Order Date</th>
                                <th>Status</th>
                                <th>Total</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                List<OrderWithDetails> ordersWithDetails = (List<OrderWithDetails>) request.getAttribute("od");
                                if (ordersWithDetails != null && !ordersWithDetails.isEmpty()) {
                                    for (OrderWithDetails owd : ordersWithDetails) {
                                        Order order = owd.getOrder();
                                        Account customer = order.getAccount();
                            %>
                            <tr>
                        <form action="<%= request.getContextPath() %><%=Const.ADMIN_UPDATE_ORDER%>" method="POST">
                            <td>#<%= order.getOrderId() %></td>
                            <td><%= customer != null ? customer.getFullName() : "N/A" %></td>
                            <td><%= order.getOrderDate() != null ? order.getOrderDate().toLocalDate() : "" %></td>

                            <td>
                                <%
                                    String status = order.getStatus() != null ? order.getStatus().name() : "Unknown";
                                    String statusClass = "status-" + status.toLowerCase(); 
                                %>
                                <input type="hidden" name="orderId" value="<%= order.getOrderId() %>" />
                                <select name="status" class="form-select form-select-sm <%= statusClass %>">
                                    <option value="PENDING" <%= "PENDING".equals(status) ? "selected" : "" %>>Pending</option>
                                    <option value="CONFIRMED" <%= "CONFIRMED".equals(status) ? "selected" : "" %>>Confirmed</option>
                                    <option value="SHIPPED" <%= "SHIPPED".equals(status) ? "selected" : "" %>>Shipped</option>
                                    <option value="DELIVERED" <%= "DELIVERED".equals(status) ? "selected" : "" %>>Delivered</option>
                                    <option value="CANCELLED" <%= "CANCELLED".equals(status) ? "selected" : "" %>>Cancelled</option>
                                    <option value="FAILED" <%= "FAILED".equals(status) ? "selected" : "" %>>Failed</option>
                                </select>
                            </td>

                            <td><%= String.format("%.0f", owd.getTotal()) %> VNĐ</td>
                            <td>
                                <%
                                    String encodedOrderId = Base64Utils.encode(String.valueOf(order.getOrderId()));
                                    String encodedAction = Base64Utils.encode("ADMIN");
                                %>
                                <a href="<%= request.getContextPath() + Const.ADMIN_VIEW_ORDER_DETAIL_URL + "?id=" + encodedOrderId + "&action=" +  encodedAction %>" class="btn btn-info btn-sm">
                                    <i class="fas fa-eye"></i> View
                                </a>
                                <button name="action" value="UPDATE_STATUS" type="submit" class="btn btn-success btn-sm">
                                    <i class="fas fa-save"></i> Save
                                </button>
                            </td>
                        </form>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="6" class="text-center text-danger">No orders found.</td>
                        </tr>
                        <%
                            }
                        %>
                        </tbody>
                    </table>
                </div>
            </main>
            <div style="height:40px;"></div>
        </div>
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/style.js" type="text/javascript"></script>
    </body>
</html> 
