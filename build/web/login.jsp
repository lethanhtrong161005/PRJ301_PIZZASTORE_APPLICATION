<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pizzastore.utils.Const" %>
<jsp:include page="message.jsp" />
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Login - PizzaStore</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/login.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />
        <!-- Main Content -->
        <div class="bg-login d-flex flex-column flex-grow-1" style="min-height: 100vh;">
            <main class="container py-5">
                <div class="row justify-content-center">
                    <div class="col-md-8 col-lg-6">
                        <div class="bg-white rounded-3 shadow-sm p-4">
                            <h2 class="mb-2">Please log in here.</h2>
                            <p class="mb-4 text-muted">Enter your details below</p>
                            <form action="<%=request.getContextPath()%><%=Const.LOGIN_URL%>" method="POST" id="loginForm">
                                <div class="mb-3 row align-items-center">
                                    <label for="username" class="col-sm-3 col-form-label fw-bold">User Name</label>
                                    <div class="col-sm-9">
                                        <input name="txtUserName" type="text" class="form-control" id="username">
                                    </div>
                                </div>
                                <div class="mb-4 row align-items-center">
                                    <label for="password" class="col-sm-3 col-form-label fw-bold">Password</label>
                                    <div class="col-sm-9">
                                        <input name="txtPassword" type="password" class="form-control" id="password">
                                    </div>
                                </div>
                                <div class="d-flex justify-content-start">
                                    <button type="submit" class="btn btn-primary px-4">Log in</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </main>
        </div>
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/login.js"></script>
    </body>
</html> 
