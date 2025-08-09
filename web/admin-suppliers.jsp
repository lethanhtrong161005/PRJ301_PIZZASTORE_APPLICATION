<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.model.Supplier" %>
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
        <title>Suppliers Admin</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/suppliers.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />
        <!-- Main Content -->
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <h1 style="margin-top:30px;">Suppliers</h1>
                <ul class="nav nav-tabs mb-3" id="adminTabNav">
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %><%= Const.ADMIN_URL %>">Product</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %><%= Const.ADMIN_CATEGORY_URL %>">Categories</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="<%= request.getContextPath() %><%=Const.ADMIN_SUPPLIER_URL %>">Suppliers</a>
                    </li>
                </ul>
                <button class="btn btn-success mb-3 add-green" id="addSupplierBtn">Add New</button>
                <!-- Inline Add Supplier Form -->
                <%
                    Map<String, List<String>> fieldErrors = (Map<String, List<String>>) request.getAttribute("fieldErrors");
                    String oldCompanyName = request.getAttribute("companyName") != null ? (String) request.getAttribute("companyName") : "";
                    String oldAddress = request.getAttribute("address") != null ? (String) request.getAttribute("address") : "";
                    String oldPhone = request.getAttribute("phone") != null ? (String) request.getAttribute("phone") : "";
                    boolean oldStatus = "true".equalsIgnoreCase((String) request.getAttribute("status"));
                    boolean showForm = fieldErrors != null && !fieldErrors.isEmpty();
                %>
                <form id="addSupplierForm"
                      class="mb-3"
                      style="<%= showForm ? "" : "display:none;" %>; background:#fafbfc; border-radius:8px; padding:16px; border:1px solid #eee; align-items:center;"
                      autocomplete="off"
                      action="<%= request.getContextPath() + Const.ADD_SUPPLIER_URL %>"
                      method="POST">
                    <div class="row g-2 align-items-center">
                        <div class="col-auto">
                            <input type="text" class="form-control" name="companyName" placeholder="Company Name" value="<%= oldCompanyName %>" style="min-width:180px;">
                            <%= showFieldError(fieldErrors, "companyName") %>
                        </div>
                        <div class="col-auto">
                            <input type="text" class="form-control" name="address" placeholder="Address" value="<%= oldAddress %>" style="min-width:220px;">
                            <%= showFieldError(fieldErrors, "address") %>
                        </div>
                        <div class="col-auto">
                            <input type="text" class="form-control" name="phone" placeholder="Phone" value="<%= oldPhone %>" style="min-width:140px;">
                            <%= showFieldError(fieldErrors, "phone") %>
                        </div>
                        <div class="col-auto d-flex align-items-center">
                            <input type="checkbox" class="form-check-input" name="status" value="true" <%= oldStatus ? "checked" : "" %>>
                            <label for="status" class="form-check-label ms-2">Active</label>
                        </div>
                        <div class="col-auto">
                            <button type="submit" class="btn btn-success" id="saveSupplierBtn">Save</button>
                        </div>
                        <div class="col-auto">
                            <button type="button" class="btn btn-secondary" id="cancelSupplierBtn">Cancel</button>
                        </div>
                    </div>
                </form>
                <div class="table-responsive">
                    <table class="table table-hover align-middle" id="suppliersTable">
                        <thead>
                            <tr>
                                <th>Company Name</th>
                                <th>Address</th>
                                <th>Phone</th>
                                <th>Status</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody id="suppliersTableBody">
                            <%
                                List<Supplier> suppliers = (List<Supplier>) request.getAttribute("suppliers");
                                if (suppliers != null && !suppliers.isEmpty()) {
                                    for (Supplier sup : suppliers) {
                            %>
                            <tr>
                        <form action="<%= request.getContextPath() + Const.ADMIN_SUPPLIER_URL %>" method="POST" class="d-flex align-items-center">
                            <input type="hidden" name="id" value="<%= sup.getSupplierId() %>">
                            <td>
                                <input type="text" class="form-control form-control-sm" name="companyName"
                                       value="<%= sup.getCompanyName() %>">
                            </td>
                            <td>
                                <input type="text" class="form-control form-control-sm" name="address"
                                       value="<%= sup.getAddress() %>">
                            </td>
                            <td>
                                <input type="text" class="form-control form-control-sm" name="phone"
                                       value="<%= sup.getPhone() %>">
                            </td>
                            <td class="text-center">
                                <input type="hidden" name="status" value="false">
                                <input type="checkbox" class="form-check-input" name="status" value="true"
                                       <%= sup.isStatus() ? "checked" : "" %>>
                            </td>
                            <td class="d-flex align-items-center gap-2">
                                <button type="submit" class="btn btn-sm btn-primary" name="action" value="SAVE">Save</button>
                                <button type="submit" class="btn btn-sm btn-danger" name="action" value="DELETE"
                                        onclick="return confirm('Are you sure you want to delete this supplier?')">Delete</button>
                            </td>
                        </form>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="5" class="text-center text-warning">No suppliers found.</td>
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
        <script src="<%= request.getContextPath() %>/js/suppliers.js" type="text/javascript"></script>
    </body>
</html> 
