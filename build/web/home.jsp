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
        <title>PizzaStore - Home</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/home.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />

        <!-- Main Content -->
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="container py-4">
                <h1 class="fw-bold mb-4">Pizzas Menu</h1>
                <form action="<%=request.getContextPath() %><%=Const.HOME_SEARCH_URL%>" 
                      method="GET" 
                      class="row mb-4" 
                      id="searchForm" 
                      autocomplete="off" 
                      onsubmit="return encodeSearchForm()">

                    <div class="col-md-4 col-12 mb-2 mb-md-0">
                        <label class="fw-bold mb-1" for="searchName">Name</label>
                        <input type="text" class="form-control" id="searchName" placeholder="e.g. Margarita">
                        <button type="submit" class="btn btn-info text-white mt-3" style="min-width:120px;">Search</button>
                    </div>

                    <div class="col-md-4 col-6 mb-2 mb-md-0">
                        <label class="fw-bold mb-1" for="minPrice">Min (VNĐ)</label>
                        <input type="number" class="form-control" id="minPrice" placeholder="e.g. 1000" min="1000">
                    </div>

                    <div class="col-md-4 col-6 mb-2 mb-md-0">
                        <label class="fw-bold mb-1" for="maxPrice">Max (VNĐ)</label>
                        <input type="number" class="form-control" id="maxPrice" placeholder="e.g. 100000" min="1000">
                    </div>

                    <input type="hidden" name="name" id="encodedName">
                    <input type="hidden" name="minPrice" id="encodedMin">
                    <input type="hidden" name="maxPrice" id="encodedMax">
                </form>

                <h4 class="mb-3">All Pizzas</h4>
                <div class="row g-4" id="pizzaList">
                    <%
                        List<Product> list = (List<Product>)request.getAttribute("products");
                            if(list != null && !list.isEmpty()){
                                for(Product p : list){
                    %>

                    <div class="col-md-4 col-sm-6">
                        <div class="pizza-card h-100 d-flex flex-column justify-content-between">
                            <img src="<%=request.getContextPath() + Const.PATH_URL + p.getProductImage() %>" alt="<%=p.getProductImage() %>" class="pizza-img">
                            <div class="p-3 flex-grow-1 d-flex flex-column justify-content-between">
                                <div>
                                    <div class="d-flex justify-content-between align-items-center mb-1">
                                        <span class="pizza-title"><%=p.getProductName()%></span>
                                        <span class="pizza-price"><%= String.format("%.0f", p.getUnitPrice()) %> VNĐ</span>
                                    </div>
                                    <div class="pizza-category mb-1">Category: <span class="fw-bold"><%= p.getCategory().getCategoryName()%></span></div>
                                    <div class="pizza-desc mb-2"><%= p.getDescription()%></div>
                                </div>
                                <form action="<%= request.getContextPath() %><%= Const.ADD_CART_URL %>" method="POST">
                                    <input type="hidden" name="productId" value="<%= p.getProductId() %>" />
                                    <button type="submit" class="add-pizza-btn btn mt-auto">Add Pizza</button>
                                </form>
                            </div>
                        </div>
                    </div>
                    <%
                        }
                    } 
                    %>

                </div>
            </main>
            <div style="height:40px;"></div>
        </div>
        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/style.js" type="text/javascript"></script>
    </body>
</html> 
