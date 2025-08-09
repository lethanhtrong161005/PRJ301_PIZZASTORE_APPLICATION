<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pizzastore.model.Category" %>
<%@ page import="pizzastore.model.Supplier" %>
<%@ page import="pizzastore.model.Product" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.utils.Base64Utils" %>
<%@ page import="java.util.Map" %>
<jsp:include page="/message.jsp" />
<%@ include file="/field-error-helper.jsp" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Edit Product</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/create-product.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />

        <%
            Product product = (Product) request.getAttribute("product");
            List<Supplier> suppliers = (List<Supplier>) request.getAttribute("suppliers");
            List<Category> categories = (List<Category>) request.getAttribute("categories");
            Map<String, List<String>> fieldErrors = (Map<String, List<String>>) request.getAttribute("fieldErrors");
        %>
        <!-- Main Content -->
        <%
            if(product != null){
        %>
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <h1 style="margin-top:30px;">Edit Product</h1>
                <form id="editProductForm" action="<%= request.getContextPath()%><%=Const.EDIT_PRODUCT_URL%>" method="POST" enctype="multipart/form-data" class="row g-3">
                    <input type="hidden" name="id" value="<%= Base64Utils.encode(String.valueOf(product.getProductId())) %>">

                    <div class="col-md-6">
                        <label for="productName" class="form-label">Product Name</label>
                        <input type="text" class="form-control" id="productName" name="productName"
                               value="<%= product.getProductName() %>">
                        <%= showFieldError(fieldErrors, "productName") %>
                    </div>

                    <div class="col-md-6">
                        <label for="supplier" class="form-label">Supplier</label>
                        <select class="form-select" id="supplier" name="supplierId">
                            <option value="">Choose...</option>
                            <%
                                if (suppliers != null) {
                                    for (Supplier s : suppliers) {
                                        boolean selected = s.getSupplierId() == product.getSupplier().getSupplierId();
                            %>
                            <option value="<%= s.getSupplierId() %>" <%= selected ? "selected" : "" %>><%= s.getCompanyName() %></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                        <%= showFieldError(fieldErrors, "supplierId") %>
                    </div>

                    <div class="col-md-6">
                        <label for="category" class="form-label">Category</label>
                        <select class="form-select" id="category" name="categoryId">
                            <option value="">Choose...</option>
                            <%
                                if (categories != null) {
                                    for (Category c : categories) {
                                        boolean selected = c.getCategoryId() == product.getCategory().getCategoryId();
                            %>
                            <option value="<%= c.getCategoryId() %>" <%= selected ? "selected" : "" %>><%= c.getCategoryName() %></option>
                            <%
                                    }
                                }
                            %>
                        </select>
                        <%= showFieldError(fieldErrors, "categoryId") %>
                    </div>

                    <div class="col-md-6">
                        <label for="quantityPerUnit" class="form-label">Quantity Per Unit</label>
                        <input type="text" class="form-control" id="quantityPerUnit" name="quantityPerUnit"
                               value="<%= product.getQuantityPerUnit() %>">
                        <%= showFieldError(fieldErrors, "quantityPerUnit") %>
                    </div>

                    <div class="col-md-6">
                        <label for="unitPrice" class="form-label">Unit Price (VNĐ)</label>
                        <input type="number" class="form-control" id="unitPrice" name="unitPrice" step="0.01"
                               value="<%= String.format("%.0f", product.getUnitPrice())%>">
                        <%= showFieldError(fieldErrors, "unitPrice") %>
                    </div>

                    <div class="col-md-6">
                        <label for="productImage" class="form-label">Product Image</label>
                        <input type="file" class="form-control" id="productImage" name="productImage" accept="image/*">
                        <%= showFieldError(fieldErrors, "productImage") %>
                        <% if (product.getProductImage() != null && !product.getProductImage().isEmpty()) { %>
                        <div class="mt-2">
                            <img src="<%= request.getContextPath() + Const.PATH_URL + "/" + product.getProductImage() %>" alt="Product Image" width="120">
                        </div>
                        <% } %>
                    </div>

                    <div class="col-12">
                        <label for="description" class="form-label">Description</label>
                        <textarea class="form-control" id="description" name="description" rows="2"><%= product.getDescription() %></textarea>
                        <%= showFieldError(fieldErrors, "description") %>
                    </div>

                    <div class="col-12">
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" id="chWeek" name="isPizzaOfTheWeek" value="true"
                                   <%= product.isIsPizzaOfTheWeek() ? "checked" : "" %>>
                            <label class="form-check-label" for="chWeek">
                                Is Pizza Of The Week
                            </label>
                        </div>
                    </div>

                    <div class="col-12">
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" id="chStatus" name="isStatus" value="true"
                                   <%= product.isStatus() ? "checked" : "" %>>
                            <label class="form-check-label" for="chStatus">
                                Is Status
                            </label>
                        </div>
                    </div>

                    <div class="col-12 d-flex gap-2">
                        <button type="submit" name="action" value="<%= Base64Utils.encode("EDIT") %>" class="btn btn-primary">Edit Product</button>
                        <a href="<%=request.getContextPath()%><%=Const.ADMIN_URL%>" class="btn btn-secondary">Back</a>
                    </div>
                </form>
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
        <script src="<%= request.getContextPath() %>/js/create-product.js" type="text/javascript"></script>
    </body>
</html> 
