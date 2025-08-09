<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.model.Cart" %>
<%@ page import="pizzastore.model.CartItem" %>
<%@ page import="pizzastore.model.Account" %>
<jsp:include page="/message.jsp" />
<%
    Account acc = (Account) session.getAttribute("account");
    Cart cart = null;
    if (acc != null) {
        cart = (Cart) session.getAttribute("cart_" + acc.getAccountId());
    }
    double total = 0;
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Shopping Cart - PizzaStore</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/cart.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="/header.jsp" />
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1 px-3">
                <div class="d-flex justify-content-between align-items-center mt-4">
                    <h1><i class="fas fa-shopping-cart me-2"></i>Shopping Cart</h1>
                    <a href="<%=request.getContextPath()%><%=Const.HOME_URL%>" class="btn btn-outline-primary">
                        <i class="fas fa-arrow-left me-2"></i>Continue Shopping
                    </a>
                </div>

                <% if (cart != null && cart.getCart() != null && !cart.getCart().isEmpty()) { %>
                <% for (CartItem item : cart.getCart().values()) {
                    double unitPrice = item.getProduct().getUnitPrice();
                    int quantity = item.getQuantity();
                    double subtotal = unitPrice * quantity;
                    total += subtotal;
                %>
                <div class="cart-item border-bottom py-3 px-3">
                    <div class="row align-items-center">
                     
                        <div class="col-1 text-center">
                            <input type="checkbox" name="orderItems" form="orderForm" value="<%= item.getProduct().getProductId() %>" checked>
                        </div>

                        <!-- Hình ảnh -->
                        <div class="col-md-2 col-3">
                            <img src="<%=request.getContextPath()%><%=Const.PATH_URL%><%= item.getProduct().getProductImage() %>"
                                 alt="<%= item.getProduct().getProductName() %>"
                                 style="width: 80px; height: 80px; object-fit: cover; border-radius: 8px;">
                        </div>

                        <!-- Thông tin sản phẩm -->
                        <div class="col-md-3 col-6">
                            <h6><%= item.getProduct().getProductName() %></h6>
                            <p class="mb-1"><%= item.getProduct().getDescription() %></p>
                            <div><%= String.format("%.0f", unitPrice) %> VNĐ</div>

                            <!-- Hidden input để gửi cùng orderForm -->
                            <input type="hidden" name="price_<%= item.getProduct().getProductId() %>" form="orderForm" value="<%= unitPrice %>">
                            <input type="hidden" name="desc_<%= item.getProduct().getProductId() %>" form="orderForm" value="<%= item.getProduct().getDescription() %>">
                            <input type="hidden" name="quantity_<%= item.getProduct().getProductId() %>" form="orderForm" value="<%= quantity %>">
                        </div>

                        <!-- Form update riêng -->
                        <div class="col-md-3 col-6 d-flex align-items-center">
                            <form action="<%=request.getContextPath()%><%=Const.EDIT_CART_URL%>" method="POST" class="d-flex w-100">
                                <input type="hidden" name="productId" value="<%= item.getProduct().getProductId() %>">
                                <input type="number" name="quantity" value="<%= quantity %>" min="1"
                                       class="form-control form-control-sm me-2" style="max-width: 70px;">
                                <button type="submit" class="btn btn-outline-primary btn-sm" title="Update quantity">
                                    <i class="fas fa-sync-alt"></i>
                                </button>
                            </form>
                        </div>

                        <!-- Subtotal & remove -->
                        <div class="col-md-2 col-3 text-end">
                            <div class="fw-bold mb-2"><%= String.format("%.0f", subtotal) %> VNĐ</div>
                            <form action="<%=request.getContextPath()%><%=Const.REMOVE_CART_URL%>" method="POST">
                                <input type="hidden" name="productId" value="<%= item.getProduct().getProductId() %>">
                                <button type="submit" class="btn btn-link text-danger p-0" title="Remove item">
                                    <i class="fas fa-trash"></i>
                                </button>
                            </form>
                        </div>
                    </div>
                </div>
                <% } %>

                <!-- Form đặt hàng tách biệt -->
                <form id="orderForm" action="<%=request.getContextPath()%><%=Const.ORDER_PREVIEW_URL%>" method="post">
                    <div class="mt-4 text-end">
                        <button class="btn btn-success px-4" type="submit">
                            <i class="fas fa-shopping-bag me-2"></i>Order Now
                        </button>
                    </div>
                </form>
                
                <% } else { %>
                <!-- Cart trống -->
                <div class="text-center py-5">
                    <i class="fas fa-shopping-cart fa-3x text-muted mb-3"></i>
                    <h4 class="text-muted">Your cart is empty</h4>
                    <a href="<%=request.getContextPath()%><%=Const.HOME_URL%>" class="btn btn-primary">
                        <i class="fas fa-plus me-2"></i>Add Items
                    </a>
                </div>
                <% } %>
            </main>
            <div style="height:40px;"></div>
        </div>

        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/cart.js" type="text/javascript"></script>
    </body>
</html>
