<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="pizzastore.model.Account" %>
<%@ page import="pizzastore.model.Cart" %>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.model.Category" %>
<%@ page import="java.util.List" %>

<%
    Account acc = (Account) session.getAttribute("account");
    int cartSize = 0;
    if (acc != null) {
        Cart cart = (Cart) session.getAttribute("cart_" + acc.getAccountId());
        if (cart != null) {
            cartSize = cart.size();
        }
    }
%>

<header class="header-footer">
    <nav class="navbar navbar-expand-lg navbar-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="<%=request.getContextPath()%><%=Const.HOME_URL%>">PizzaStore</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="<%=request.getContextPath()%><%=Const.HOME_URL%>">Pizzas</a>
                    </li>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="categoriesDropdown" role="button" data-bs-toggle="dropdown">
                            Categories
                        </a>
                        <ul class="dropdown-menu">
                            <%
                            List<Category> categories = (List<Category>) request.getAttribute("categories");
                            if (categories != null) {
                                for (Category c : categories) {
                            %>

                            <li>
                                <form method="POST" action="<%= request.getContextPath() %><%=Const.CATEGORY_URL%>" style="margin: 0;">
                                    <input type="hidden" name="categoryId" value="<%= c.getCategoryId() %>"/>
                                    <button type="submit" class="dropdown-item" style="background: none; border: none; padding: 0; text-align: left;">
                                        <%= c.getCategoryName() %>
                                    </button>
                                </form>
                            </li>
                            <%
                                    }
                                }
                            %>
                        </ul>

                    <li class="nav-item"><a class="nav-link" href="#">Reviews</a></li>


                    <li class="nav-item"><a class="nav-link" href="<%=request.getContextPath()%><%=Const.ORDER_VIEW_URL%>">Orders</a></li>

                </ul>

                <% if (acc == null) { %>

                <div class="d-flex align-items-center gap-2">
                    <a class="btn btn-outline-light btn-md px-3 fw-bold" href="<%=request.getContextPath()%><%=Const.REGISTER_ACCOUNT_URL%>">Register</a>
                    <a class="btn btn-light btn-md text-primary px-3 fw-bold" href="<%=request.getContextPath()%><%=Const.LOGIN_URL%>">Log in</a>
                </div>
                <% } else { %>

                <span class="navbar-text me-3">Welcome, <%= acc.getFullName() %></span>

                <% if (acc.getType() == 1) { %>
                <a class="btn btn-outline-light me-2" href="<%=request.getContextPath()%><%=Const.ADMIN_URL%>">Admin Page</a>
                <% } %>

                <a class="btn btn-outline-light me-2 cart-icon active" href="<%=request.getContextPath()%><%=Const.VIEW_CART_URL%>" title="Shopping Cart">
                    <i class="fas fa-shopping-cart"></i>
                    <span class="cart-badge"><%= cartSize %></span>
                </a>

                <a class="btn btn-light" href="<%=request.getContextPath()%><%=Const.LOGOUT_URL%>">Log Out</a>
                <% } %>
            </div>
        </div>
    </nav>
</header>
