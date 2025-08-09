<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.model.CartItem" %>
<%@ page import="pizzastore.model.Product" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="java.util.List" %>
<jsp:include page="/message.jsp" />

<%
    List<CartItem> items = (List<CartItem>) request.getAttribute("selectedItems");
    double total = (double) request.getAttribute("total");
    double freight = (double) request.getAttribute("freight");
    double grandTotal = (double) request.getAttribute("grandTotal");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Order Preview</title>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="/header.jsp" />

        <div class="container mt-5">
            <h2 class="mb-4">Order Preview</h2>

            <form action="<%=request.getContextPath()%><%=Const.ORDER_SUBMIT_URL%>" method="POST">
                <table class="table table-bordered align-middle">
                    <thead class="table-light">
                        <tr>
                            <th>Image</th>
                            <th>Name</th>
                            <th>Description</th>
                            <th>Quantity</th>
                            <th>Unit Price</th>
                            <th>Subtotal</th>
                            <th>Shipping Fee</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (CartItem item : items) {
                            Product p = item.getProduct();
                            double sub = p.getUnitPrice() * item.getQuantity();
                        %>
                        <tr>
                            <td><img src="<%=request.getContextPath()%><%=Const.PATH_URL%><%= p.getProductImage() %>" style="width: 60px; height: 60px; object-fit: cover;"></td>
                            <td><%= p.getProductName() %></td>
                            <td><%= p.getDescription() %></td>
                            <td><%= item.getQuantity() %></td>
                            <td><%= String.format("%.0f", p.getUnitPrice()) %> VNĐ</td>
                            <td><%= String.format("%.0f", sub) %> VNĐ</td>
                            <td class="text-center">

                                <%= String.format("%.0f", freight) %> VNĐ
                            </td>


                    <input type="hidden" name="productIds" value="<%= p.getProductId() %>">
                    <input type="hidden" name="quantity_<%= p.getProductId() %>" value="<%= item.getQuantity() %>">
                    </tr>
                    <% } %>
                    </tbody>
                    <tfoot>
                        <tr>
                            <td colspan="5" class="text-end"><strong>Subtotal:</strong></td>
                            <td><strong><%= String.format("%.0f", total) %> VNĐ</strong></td>
                        </tr>
                        <tr>
                            <td colspan="5" class="text-end"><strong>Shipping Fee:</strong></td>
                            <td><strong><%= String.format("%.0f", freight) %> VNĐ</strong></td>
                        </tr>
                        <tr>
                            <td colspan="5" class="text-end"><strong>Grand Total:</strong></td>
                            <td><strong class="text-success"><%= String.format("%.0f", grandTotal) %> VNĐ</strong></td>
                        </tr>
                        <tr>
                            <td colspan="5" class="text-end"><strong>Required Date:</strong></td>
                            <td>
                                <input type="date" name="requiredDate" class="form-control"
                                       min="<%= java.time.LocalDate.now().plusDays(0) %>">
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="shipAddress">Shipping Address:</label>
                            </td>
                            <td>
                                <!-- This will be auto-filled by JS -->
                                <input type="text" name="shipAddress" id="shipAddress" class="form-control mb-2" placeholder="Enter your shipping address" />

                                <!-- Address Dropdowns -->
                                <div class="row g-2">
                                    <div class="col-md-4">
                                        <select id="province" class="form-select form-select-sm">
                                            <option value="">Select Province</option>
                                        </select>
                                    </div>
                                    <div class="col-md-4">
                                        <select id="district" class="form-select form-select-sm">
                                            <option value="">Select District</option>
                                        </select>
                                    </div>
                                    <div class="col-md-4">
                                        <select id="ward" class="form-select form-select-sm">
                                            <option value="">Select Ward</option>
                                        </select>
                                    </div>
                                </div>
                            </td>
                        </tr>
                    </tfoot>
                </table>

                <!-- Hidden for POST -->
                <input type="hidden" name="freight" value="<%= freight %>">
                <input type="hidden" name="grandTotal" value="<%= grandTotal %>">

                <div class="text-end mt-3">
                    <button type="submit" class="btn btn-success px-4">
                        <i class="fas fa-check me-2"></i>Confirm Order
                    </button>
                    <a href="<%=request.getContextPath()%><%=Const.VIEW_CART_URL%>" class="btn btn-secondary ms-2 px-4">
                        Cancel
                    </a>
                </div>
            </form>
        </div>

        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%=request.getContextPath()%>/js/address-selector.js"></script>
        <script>
            document.addEventListener("DOMContentLoaded", function () {
                initAddressSelector({
                    provinceId: "province",
                    districtId: "district",
                    wardId: "ward",
                    outputId: "shipAddress"
                });
            });
        </script>

    </body>
</html>
