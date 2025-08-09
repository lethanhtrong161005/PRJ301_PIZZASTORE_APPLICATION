<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.model.Product" %>
<%@ page import="pizzastore.model.Category" %>
<%@ page import="pizzastore.model.Supplier" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.utils.Base64Utils" %>
<%@ page import="java.util.List" %>
<jsp:include page="/message.jsp" />
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Confirm Delete Pizza</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/pizza-delete.css" rel="stylesheet" type="text/css"/>
    </head>
    <body style="opacity:0; transition: opacity 0.7s;">
        <!-- Header -->
        <jsp:include page="/header.jsp" />

        <%
                Product product = (Product) request.getAttribute("product");
                if (product != null) {
                    Category category = product.getCategory();
                    Supplier supplier = product.getSupplier();
        %>
        <!-- Main Content -->
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <div class="d-flex justify-content-between align-items-center mt-4 mb-3">
                    <h1 class="fw-bold text-danger mb-0">Confirm Delete Pizza</h1>
                    <a href="<%=request.getContextPath()%><%=Const.ADMIN_URL%>" class="btn btn-outline-secondary btn-lg px-4">Back</a>
                </div>
                <div class="row g-4 align-items-center" id="pizzaDeleteContainer">
                    <div class="col-md-5 text-center">
                        <img src="<%=request.getContextPath() + Const.PATH_URL + product.getProductImage() %>" alt="<%=product.getProductImage()%>" class="img-fluid rounded shadow-lg pizza-img-detail">
                    </div>
                    <div class="col-md-7">
                        <div class="card shadow-sm border-0">
                            <div class="card-body">
                                <h2 class="card-title fw-bold text-success mb-3"><%= product.getProductName() %></h2>
                                <p class="mb-2"><span class="badge bg-primary"><%= category != null ? category.getCategoryName() : "" %></span> 
                                    <span class="badge bg-info text-dark"><%= supplier != null ? supplier.getCompanyName() : "" %></span></p>
                                <table class="table table-borderless mb-0">
                                    <tbody>
                                        <tr><th>Quantity Per Unit</th><td><%= product.getQuantityPerUnit() %></td></tr>
                                        <tr><th>Unit Price</th><td><span class="fw-bold text-danger"><%= String.format("%.0f", product.getUnitPrice())  %> VNĐ</span></td></tr>
                                        <tr><th>Description</th><td><%= product.getDescription() %></td></tr>
                                        <tr><th>Is Pizza Of The Week</th><td><%= product.isIsPizzaOfTheWeek() ? "Yes" : "No" %></td></tr>
                                        <tr><th>Status</th><td><%= product.isStatus() ? "Active" : "Inactive" %></td></tr>
                                        <tr><th>Created At</th><td><%= product.getCreatedAt() != null ? product.getCreatedAt().toLocalDate() : "" %></td></tr>
                                    </tbody>
                                </table>
                                <div class="mt-4 d-flex gap-3">
                                    <form action="<%=request.getContextPath()%><%=Const.DELETE_PRODUCT_URL%>" method="POST" style="display:inline;">
                                        <input type="hidden" name="id" value="<%= Base64Utils.encode(String.valueOf(product.getProductId())) %>"> 
                                        <button name="action" value="<%= Base64Utils.encode("DELETE")%>" type="submit" class="btn btn-danger btn-lg px-4">Delete</button>
                                    </form>
                                    <a href="<%=request.getContextPath()%><%=Const.ADMIN_URL%>" class="btn btn-secondary btn-lg px-4">Cancel</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </main>
            <%
                } else {
            %>
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <div class="container d-flex justify-content-center align-items-center mt-5">
                    <div class="card text-center shadow" style="max-width: 500px; width: 100%;">
                        <div class="card-body">
                            <h4 class="card-title text-danger mb-3">Product not found.</h4>
                            <a href="<%=request.getContextPath()%><%=Const.ADMIN_URL%>" class="btn btn-outline-secondary btn-lg px-4">Back</a>
                        </div>
                    </div>
                </div>
            </main>
            <%
                }
            %>
            <div style="height:40px;"></div>
        </div>
        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/pizza-delete.js" type="text/javascript"></script>
    </body>
</html> 
