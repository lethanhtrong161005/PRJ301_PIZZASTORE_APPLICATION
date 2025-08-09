<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pizzastore.model.Category" %>
<%@ page import="pizzastore.model.Supplier" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.utils.Base64Utils" %>
<%@ page import="java.util.Map" %>
<jsp:include page="/message.jsp" />
<%@ include file="/field-error-helper.jsp" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Create Product</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/create-product.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />

        <%
            List<Supplier> suppliers = (List<Supplier>) request.getAttribute("suppliers");
            List<Category> categories = (List<Category>) request.getAttribute("categories");
            Map<String, List<String>> fieldErrors = (Map<String, List<String>>) request.getAttribute("fieldErrors");
        %>

        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <h1 style="margin-top:30px;">Create New Product</h1>
                <form action="<%=request.getContextPath()%><%=Const.CREATE_PRODUCT_URL%>" method="POST" class="row g-3" enctype="multipart/form-data">
                    <!-- Product Name -->
                    <div class="col-md-6">
                        <label for="productName" class="form-label">Product Name</label>
                        <input name="productName" type="text"
                               class="form-control <%= (fieldErrors != null && fieldErrors.containsKey("productName")) ? "is-invalid" : "" %>"
                               id="productName"
                               value="<%= request.getAttribute("productName") != null ? request.getAttribute("productName") : "" %>">
                        <%= showFieldError(fieldErrors, "productName") %>
                    </div>

                    <!-- Supplier -->
                    <div class="col-md-6">
                        <label for="supplier" class="form-label">Supplier</label>
                        <select name="supplierId"
                                class="form-select <%= (fieldErrors != null && fieldErrors.containsKey("supplierId")) ? "is-invalid" : "" %>"
                                id="supplier">
                            <option value=""> <-- Select Supplier --> </option>
                            <%
                                String selectedSupplierId = String.valueOf(request.getAttribute("supplierId"));
                                if (suppliers != null) {
                                    for (Supplier s : suppliers) {
                                        boolean selected = String.valueOf(s.getSupplierId()).equals(selectedSupplierId);
                            %>
                            <option value="<%=s.getSupplierId()%>" <%= selected ? "selected" : "" %>><%=s.getCompanyName()%></option>
                            <%      }
                                }
                            %>
                        </select>
                        <%= showFieldError(fieldErrors, "supplierId") %>
                    </div>

                    <!-- Category -->
                    <div class="col-md-6">
                        <label for="category" class="form-label">Category</label>
                        <select name="categoryId"
                                class="form-select <%= (fieldErrors != null && fieldErrors.containsKey("categoryId")) ? "is-invalid" : "" %>"
                                id="category">
                            <option value=""> <-- Select Category --> </option>
                            <%
                                String selectedCategoryId = String.valueOf(request.getAttribute("categoryId"));
                                if (categories != null) {
                                    for (Category c : categories) {
                                        boolean selected = String.valueOf(c.getCategoryId()).equals(selectedCategoryId);
                            %>
                            <option value="<%=c.getCategoryId()%>" <%= selected ? "selected" : "" %>><%=c.getCategoryName()%></option>
                            <%      }
                                }
                            %>
                        </select>
                        <%= showFieldError(fieldErrors, "categoryId") %>
                    </div>

                    <!-- Quantity Per Unit -->
                    <div class="col-md-6">
                        <label for="quantityPerUnit" class="form-label">Quantity Per Unit</label>
                        <input name="quantityPerUnit" type="text"
                               class="form-control <%= (fieldErrors != null && fieldErrors.containsKey("quantityPerUnit")) ? "is-invalid" : "" %>"
                               id="quantityPerUnit"
                               value="<%= request.getAttribute("quantityPerUnit") != null ? request.getAttribute("quantityPerUnit") : "1 piece" %>">
                        <%= showFieldError(fieldErrors, "quantityPerUnit") %>
                    </div>

                    <!-- Unit Price -->
                    <div class="col-md-6">
                        <label for="unitPrice" class="form-label">Unit Price (VNĐ)</label>
                        <input name="unitPrice" type="number"
                               class="form-control <%= (fieldErrors != null && fieldErrors.containsKey("unitPrice")) ? "is-invalid" : "" %>"
                               id="unitPrice" step="0.01"
                               value="<%= request.getAttribute("unitPrice") != null ? request.getAttribute("unitPrice") : "" %>">
                        <%= showFieldError(fieldErrors, "unitPrice") %>
                    </div>

                    <!-- Product Image -->
                    <div class="col-md-6">
                        <label for="productImage" class="form-label">Product Image</label>
                        <input name="productImage" type="file"
                               class="form-control <%= (fieldErrors != null && fieldErrors.containsKey("productImage")) ? "is-invalid" : "" %>"
                               id="productImage" accept="image/*">
                        <%= showFieldError(fieldErrors, "productImage") %>
                    </div>

                    <!-- Description -->
                    <div class="col-12">
                        <label for="description" class="form-label">Description</label>
                        <textarea name="description"
                                  class="form-control <%= (fieldErrors != null && fieldErrors.containsKey("description")) ? "is-invalid" : "" %>"
                                  id="description" rows="2"><%= request.getAttribute("description") != null ? request.getAttribute("description") : "" %></textarea>
                        <%= showFieldError(fieldErrors, "description") %>
                    </div>

                    <!-- Is Pizza of the Week -->
                    <div class="col-12">
                        <div class="form-check">
                            <input type="hidden" name="isPizzaOfTheWeek" value="false" />
                            <input class="form-check-input" type="checkbox" id="isPizzaOfTheWeek" name="isPizzaOfTheWeek" value="true"
                                   <%= "true".equals(String.valueOf(request.getAttribute("isPizzaOfTheWeek"))) ? "checked" : "" %>>
                            <label class="form-check-label" for="isPizzaOfTheWeek">Is Pizza Of The Week</label>
                        </div>
                    </div>

                    <!-- Submit -->
                    <div class="col-12 d-flex gap-2">
                        <button name="action" value="<%= Base64Utils.encode("CREATE") %>" type="submit" class="btn btn-success">Create Product</button>
                        <a href="<%= request.getContextPath() %><%= Const.ADMIN_URL %>" class="btn btn-secondary">Back</a>
                    </div>
                </form>
            </main>
            <div style="height:40px;"></div>
        </div>

        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/create-product.js" type="text/javascript"></script>
    </body>
</html>
