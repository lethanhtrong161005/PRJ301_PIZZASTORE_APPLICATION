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
<%@ page import="pizzastore.model.enums.OrderStatus" %>
<jsp:include page="/message.jsp" />
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Order Detail - PizzaStore</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />

        <!-- Main Content -->
        <%
            OrderWithDetails od = (OrderWithDetails) request.getAttribute("od");
            Order order = od.getOrder();
            List<OrderDetail> details = od.getDetails();
            Account customer = order.getAccount();
        %>

        <div class="container mt-5">
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h2><i class="fas fa-clipboard-check me-2"></i>Order #<%= order.getOrderId() %> Details</h2>
                <a href="<%= request.getContextPath() + Const.ORDER_VIEW_URL %>" class="btn btn-secondary">
                    <i class="fas fa-arrow-left me-2"></i>Back to My Orders
                </a>
            </div>

            <!-- Order Information -->
            <div class="row mb-4">
                <div class="col-md-6">
                    <div class="card">
                        <div class="card-header">
                            <h5 class="mb-0"><i class="fas fa-info-circle me-2"></i>Order Information</h5>
                        </div>
                        <div class="card-body">
                            <p><strong>Order ID:</strong> #<%= order.getOrderId() %></p>
                            <p><strong>Order Date:</strong> <%= order.getOrderDate() != null ? order.getOrderDate().toLocalDate() : "" %></p>
                            <p><strong>Required Date:</strong> <%= order.getRequiredDate() != null ? order.getRequiredDate().toLocalDate() : "" %></p>
                            <p><strong>Shipped Date:</strong> <%= order.getShippedDate() != null ? order.getShippedDate().toLocalDate() : "" %></p>
                            <p><strong>Status:</strong> 
                                <span class="badge bg-<%= order.getStatus() == OrderStatus.PENDING ? "warning" : (order.getStatus() == OrderStatus.CANCELLED ? "danger" : "success") %>">
                                    <%= order.getStatus() %>
                                </span>
                            </p>
                            <p><strong>Freight:</strong> <%= String.format("%,.0f₫", order.getFreight()) %></p>
                            <div class="mb-2">
                                <label class="form-label"><strong>Current Shipping Address:</strong></label>
                                <input type="text"
                                       class="form-control form-control-sm mb-3"
                                       value="<%= order.getShipAddress() %>"
                                       readonly
                                       style="max-width: 500px;" />
                                <% if (order.getStatus() == OrderStatus.PENDING) { %>
                                <label class="form-label"><strong>Update New Shipping Address:</strong></label>


                                <div class="row g-2 mb-2" style="max-width: 500px;">
                                    <div class="col-md-4">
                                        <select id="province" class="form-select form-select-sm" onchange="onProvinceChange()">
                                            <option value="">Select Province/City</option>
                                        </select>
                                    </div>
                                    <div class="col-md-4">
                                        <select id="district" class="form-select form-select-sm" onchange="onDistrictChange()">
                                            <option value="">Select District</option>
                                        </select>
                                    </div>
                                    <div class="col-md-4">
                                        <select id="ward" class="form-select form-select-sm" onchange="updateFullAddress()">
                                            <option value="">Select Ward</option>
                                        </select>
                                    </div>
                                </div>

                                <form action="<%= request.getContextPath() + Const.ORDER_EDIT_URL%>" method="GET" style="display: inline;">
                                    <input type="hidden" name="orderId" value="<%= order.getOrderId() %>" />
                                    <input type="hidden" name="action" value="UPDATE_ADDRESS" />
                                    <input type="hidden" name="status" value="<%= order.getStatus() %>" />

                                    <input type="text"
                                           name="newFullAddress"
                                           id="newFullAddress"
                                           class="form-control form-control-sm"
                                           placeholder="New full address will appear here"
                                           style="max-width: 500px; margin-bottom: 15px" />

                                    <button type="submit" class="btn btn-primary px-4" id="updateOrderBtn">
                                        <i class="fas fa-edit me-2"></i>Save
                                    </button>
                                </form>
                                <% } %>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="card">
                        <div class="card-header">
                            <h5 class="mb-0"><i class="fas fa-user me-2"></i>Customer Information</h5>
                        </div>
                        <div class="card-body">
                            <p><strong>Name:</strong> <%= customer.getFullName() %></p>
                            <p><strong>Email:</strong> <%= customer.getEmail() %></p>
                            <p><strong>Phone:</strong> <%= customer.getPhone() %></p>
                            <p><strong>Address:</strong> <%= customer.getAddress() %></p>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Products Table -->
            <div class="card">
                <div class="card-header">
                    <h5 class="mb-0"><i class="fas fa-shopping-cart me-2"></i>Order Items</h5>
                </div>
                <div class="card-body">
                    <table class="table table-bordered align-middle">
                        <thead class="table-light">
                            <tr>
                                <th>Image</th>
                                <th>Product Name</th>
                                <th>Unit Price</th>
                                <th>Quantity</th>
                                <th>Subtotal</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% double subtotal = 0; 
                               for (OrderDetail d : details) {
                                    double itemTotal = d.getUnitPrice() * d.getQuantity();
                                    subtotal += itemTotal;
                            %>
                            <tr>
                                <td><img src="<%= request.getContextPath() + Const.PATH_URL + d.getProduct().getProductImage() %>" alt="<%= d.getProduct().getProductName() %>" style="width:60px;height:60px;object-fit:cover;"></td>
                                <td><%= d.getProduct().getProductName() %></td>
                                <td><%= String.format("%,.0f₫", d.getUnitPrice()) %></td>
                                <td><%= d.getQuantity() %></td>
                                <td><%= String.format("%,.0f₫", itemTotal) %></td>
                            </tr>
                            <% } %>
                        </tbody>
                        <tfoot>
                            <tr>
                                <td colspan="4" class="text-end"><strong>Subtotal:</strong></td>
                                <td><strong><%= String.format("%,.0f₫", subtotal) %></strong></td>
                            </tr>
                            <tr>
                                <td colspan="4" class="text-end"><strong>Freight:</strong></td>
                                <td><strong><%= String.format("%,.0f₫", order.getFreight()) %></strong></td>
                            </tr>
                            <tr>
                                <td colspan="4" class="text-end"><strong>Total:</strong></td>
                                <td><strong><%= String.format("%,.0f₫", od.getTotal()) %></strong></td>
                            </tr>
                        </tfoot>
                    </table>
                    <div class="text-end mt-3"> 
                        <% if (order.getStatus() == OrderStatus.PENDING) { %>
                        <form action="<%= request.getContextPath() + Const.ORDER_EDIT_URL%>" method="POST" style="display: inline;">
                            <input type="hidden" name="orderId" value="<%= order.getOrderId() %>" />
                            <input type="hidden" name="action" value="CANCELLED_STATUS" />
                            <input type="hidden" name="status" value="CANCELLED" />
                            <button type="submit" class="btn btn-danger px-4" id="cancelOrderBtn">
                                <i class="fas fa-times me-2"></i>Cancel Order
                            </button>
                        </form>

                        <% } %>
                    </div>
                </div>
            </div>
        </div>
        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/js/all.min.js"></script>
        <script src="<%=request.getContextPath()%>/js/address-selector.js"></script>
        <script>
                                            document.addEventListener("DOMContentLoaded", function () {
                                                initAddressSelector({
                                                    provinceId: "province",
                                                    districtId: "district",
                                                    wardId: "ward",
                                                    outputId: "newFullAddress"
                                                });
                                            });
        </script>

    </body>
</html> 
