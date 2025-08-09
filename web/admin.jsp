<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pizzastore.model.Product" %>
<%@ page import="pizzastore.model.Category" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.utils.Base64Utils" %>
<jsp:include page="/message.jsp" />
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Pizzas Admin</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/admin.css" rel="stylesheet" type="text/css"/>
    </head>

    <body>
        <jsp:include page="/header.jsp" />
        <!-- Main Content -->
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <div class="d-flex justify-content-between align-items-center" style="margin-top:30px;">
                    <h1>Pizzas</h1>
                    <a href="<%= request.getContextPath() %><%=Const.MANAGER_ORDER_URL%>" class="btn btn-warning btn-lg ms-2">
                        <i class="fas fa-clipboard-list me-2"></i>Manage Orders
                    </a>
                    <a href="<%= request.getContextPath() %><%=Const.ADMIN_SALE_REPORT_URL%>" class="btn btn-primary">Sales Report</a>
                </div>
                <!-- Nav Tabs -->
                <ul class="nav nav-tabs mb-3" id="adminTabNav">
                    <li class="nav-item">
                        <a class="nav-link active" href="<%= request.getContextPath() %><%= Const.ADMIN_URL %>">Product</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %><%= Const.ADMIN_CATEGORY_URL %>">Categories</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="<%= request.getContextPath() %><%=Const.ADMIN_SUPPLIER_URL %>">Suppliers</a>
                    </li>
                </ul>
                <!-- Tab Content -->
                <div id="tab-content-product">
                    <form action="<%=request.getContextPath()%><%=Const.CREATE_PRODUCT_URL%>" method="GET" class="mb-3">
                        <button name="action" value="<%= Base64Utils.encode("SHOW") %>" type="submit" class="btn btn-success mb-3" id="createNewBtn">Create New</button>
                    </form>
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead>
                                <tr>
                                    <th>Name</th>
                                    <th>Price</th>
                                    <th>Description</th>
                                    <th>ImageUrl</th>
                                    <th>IsPizzaOfTheWeek</th>
                                    <th>Category</th>
                                    <th>Status</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody id="pizzaTableBody">
                                <%
                                    List<Product> products = (List<Product>)request.getAttribute("products");
                                    if(products != null && !products.isEmpty()){
                                        for(Product p : products){
                                %>
                                <tr>
                                    <td><%=p.getProductName()%></td>
                                    <td><%= String.format("%.0f", p.getUnitPrice()) %> VNĐ</td>
                                    <td><%= p.getDescription()%></td>
                                    <td><%= p.getProductImage()%></td>
                                    <td>
                                        <input type="checkbox" disabled <%= p.isIsPizzaOfTheWeek() ? "checked" : "" %> />
                                    </td>
                                    <td><%= p.getCategory().getCategoryName()%></td>
                                    <td>
                                        <input type="checkbox" disabled <%= p.isStatus() ? "checked" : "" %> />
                                    </td>
                                    <td>
                                        <div class="action-btns d-flex gap-2">
                                            <form method="GET" action="<%=request.getContextPath()%><%=Const.EDIT_PRODUCT_URL%>" style="display:inline;">
                                                <input type="hidden" name="id" value="<%= Base64Utils.encode(String.valueOf(p.getProductId())) %>"/>
                                                <button name="action" value="<%= Base64Utils.encode("SHOW") %>" type="submit" class="btn btn-success btn-sm">Edit</button>
                                            </form>
                                            <form method="GET" action="<%=request.getContextPath()%><%=Const.PRODUCT_DETAIL_URL%>" style="display:inline;">
                                                <input type="hidden" name="id" value="<%= Base64Utils.encode(String.valueOf(p.getProductId())) %>"/>
                                                <button type="submit" class="btn btn-info btn-sm text-white">Details</button>
                                            </form>
                                            <form method="GET" action="<%=request.getContextPath()%><%=Const.DELETE_PRODUCT_URL%>" style="display:inline;">
                                                <input type="hidden" name="id" value="<%= Base64Utils.encode(String.valueOf(p.getProductId())) %>"/>
                                                <button name="action" value="<%= Base64Utils.encode("SHOW") %>" type="submit" class="btn btn-danger btn-sm">Delete</button>
                                            </form>
                                        </div>
                                    </td>
                                </tr>
                                <%
                                    }
                                }else{ 
                                %>
                            <div class="alert alert-warning text-center">No products found.</div>
                            <%}%> 
                            </tbody>
                        </table>
                    </div>
                </div>
                <div id="tab-content-categories" style="display:none;">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead>
                                <tr>
                                    <th>Category</th>
                                    <th>Description</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr><td>Standard</td><td>Common pizzas</td></tr>
                                <tr><td>Specialities</td><td>Special pizzas</td></tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <div id="tab-content-suppliers" style="display:none;">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead>
                                <tr>
                                    <th>Name</th>
                                    <th>Address</th>
                                    <th>Phone</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr><td>Pizza Co</td><td>123 Pizza Street</td><td>0909000001</td></tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </main>
            <div style="height:40px;"></div>
        </div>
        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/admin.js" type="text/javascript"></script>
    </body>

</html>
