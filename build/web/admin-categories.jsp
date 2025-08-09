<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.model.Category" %>
<%@ page import="java.util.List" %>
<%@ page import="pizzastore.utils.Base64Utils" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="java.util.Map" %>
<jsp:include page="/message.jsp" />
<%@ include file="/field-error-helper.jsp" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Categories Admin</title>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/categories.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />
        <!-- Main Content -->
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <h1 style="margin-top:30px;">Categories</h1>
                <ul class="nav nav-tabs mb-3" id="adminTabNav">
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %><%= Const.ADMIN_URL %>">Product</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="<%= request.getContextPath() %><%= Const.ADMIN_CATEGORY_URL %>">Categories</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %><%=Const.ADMIN_SUPPLIER_URL %>">Suppliers</a>
                    </li>
                </ul>
                <button class="btn btn-success mb-3 add-green" id="addCategoryBtn">Add New</button>

                <%
                    Map<String, List<String>> fieldErrors = (Map<String, List<String>>) request.getAttribute("fieldErrors");
                    String oldCategoryName = request.getAttribute("categoryName") != null ? (String) request.getAttribute("categoryName") : "";
                    String oldDescription = request.getAttribute("description") != null ? (String) request.getAttribute("description") : "";
                    boolean oldStatus = "true".equalsIgnoreCase((String) request.getAttribute("status"));
                %>

                <form action="<%= request.getContextPath() %><%= Const.ADD_CATEGORY_URL %>" method="POST" 
                      id="addCategoryForm"
                      style="<%= (fieldErrors != null && !fieldErrors.isEmpty()) ? "" : "display:none;" %>"
                      class="border rounded p-3 bg-light">

                    <div class="row g-2 align-items-center">

                        <div class="col-md-4">
                            <input type="text" class="form-control" name="categoryName" placeholder="Category Name"
                                   value="<%= oldCategoryName %>">
                            <%= showFieldError(fieldErrors, "categoryName") %>
                        </div>

                        <div class="col-md-4">
                            <input type="text" class="form-control" name="description" placeholder="Description"
                                   value="<%= oldDescription %>">
                            <%= showFieldError(fieldErrors, "description") %>
                        </div>

                        <div class="col-md-2 d-flex align-items-center">
                            <input type="checkbox" name="status" value="true" <%= oldStatus ? "checked" : "" %>>
                            <label class="ms-2">Active</label>
                        </div>

                        <div class="col-md-2">
                            <button type="submit" class="btn btn-success">Save</button>
                            <button type="button" class="btn btn-secondary" id="cancelAddCategory">Cancel</button>
                        </div>

                    </div>
                </form>

                <div class="table-responsive">
                    <table class="table table-hover align-middle">
                        <thead>
                            <tr>
                                <!-- <th>Category ID</th> -->
                                <th>Category Name</th>
                                <th>Description</th>
                                <th>Status</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody id="categoriesTableBody">
                            <%
                                List<Category> categories = (List<Category>) request.getAttribute("categories");
                                if (categories != null && !categories.isEmpty()) {
                                    for (Category cat : categories) {
                            %>
                            <tr>
                        <form action="<%= request.getContextPath() + Const.ADMIN_CATEGORY_URL %>" method="POST" class="d-flex align-items-center">
                            <input type="hidden" name="id" value="<%= cat.getCategoryId() %>">
                            <td>
                                <input type="text" class="form-control form-control-sm" name="categoryName"
                                       value="<%= cat.getCategoryName() %>">
                            </td>
                            <td>
                                <input type="text" class="form-control form-control-sm" name="description"
                                       value="<%= cat.getDescription() %>">
                            </td>
                            <td class="text-center">
                                <input type="hidden" name="status" value="false">
                                <input type="checkbox" class="form-check-input" name="status" value="true"
                                       <%= cat.isStatus() ? "checked" : "" %> >
                            </td>
                            <td class="d-flex align-items-center gap-2">
                                <button type="submit" class="btn btn-sm btn-primary" name="action" value="SAVE">Save</button>
                                <button type="submit" class="btn btn-sm btn-danger" name="action" value="DELETE"
                                        onclick="return confirm('Are you sure you want to delete this category?')">Delete</button>
                            </td>
                        </form>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="4" class="text-center text-warning">No categories found.</td>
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
        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script>
                            document.getElementById('addCategoryBtn').onclick = function () {
                                document.getElementById('addCategoryForm').style.display = 'block';
                                this.style.display = 'none';
                            };
                            document.getElementById('cancelAddCategory').onclick = function () {
                                document.getElementById('addCategoryForm').style.display = 'none';
                                document.getElementById('addCategoryBtn').style.display = 'inline-block';
                            };

                            window.addEventListener("DOMContentLoaded", function () {
                                if (document.getElementById('addCategoryForm').style.display !== 'none') {
                                    document.getElementById('addCategoryBtn').style.display = 'none';
                                }
                            });
        </script>
    </body>
</html> 