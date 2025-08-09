<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.List" %>
<%@ page import="pizzastore.utils.Const" %>
<jsp:include page="/message.jsp" />
<%@ include file="/field-error-helper.jsp" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Register - PizzaStore</title>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/login.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/register.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <!-- Header -->
        <jsp:include page="/header.jsp" />

        <!-- Main Content -->
        <div class="bg-login d-flex flex-column flex-grow-1" style="min-height: 100vh;">
            <main class="container py-5">
                <div class="row justify-content-center">
                    <div class="col-md-8 col-lg-6">
                        <div class="bg-white rounded-4 shadow-lg p-5 border-0">
                            <h2 class="mb-3 fw-bold text-primary">Register Account</h2>
                            <form action="<%= request.getContextPath() %><%=Const.REGISTER_ACCOUNT_URL%>" method="POST" id="registerForm">
                                <div class="mb-3">
                                    <label for="username" class="form-label fw-semibold">User Name</label>
                                    <div class="text-success" style="margin-bottom: 5px"><span>Username must be 5–20 characters, only letters, digits or _</span></div>
                                    <input name="txtUserName" type="text" value="<%= request.getAttribute("oldUserName") != null ? request.getAttribute("oldUserName") : "" %>" class="form-control form-control-lg rounded-3" id="username">
                                    <%= showFieldError((Map<String, List<String>>) request.getAttribute("fieldErrors"), "txtUserName") %>
                                </div>


                                <div class="mb-3">
                                    <label for="password" class="form-label fw-semibold">Password</label>
                                    <div class="text-success" style="margin-bottom: 5px"><span>Password must be at least 6 characters</span></div>
                                    <input name="txtPassword" type="password" class="form-control form-control-lg rounded-3" id="password">
                                    <%= showFieldError((Map<String, List<String>>) request.getAttribute("fieldErrors"), "txtPassword") %>
                                </div>

                                <div class="mb-3">
                                    <label for="fullname" class="form-label fw-semibold">Full Name</label>
                                    <div class="text-success" style="margin-bottom: 5px"><span>Full name is required</span></div>
                                    <input name="txtFullName" type="text" value="<%= request.getAttribute("oldFullName") != null ? request.getAttribute("oldFullName") : "" %>" class="form-control form-control-lg rounded-3" id="fullname">
                                    <%= showFieldError((Map<String, List<String>>) request.getAttribute("fieldErrors"), "txtFullName") %>
                                </div>

                                <div class="mb-3">
                                    <label for="email" class="form-label fw-semibold">Email</label>
                                    <div class="text-success" style="margin-bottom: 5px"><span>Email is required</span></div>
                                    <input name="txtEmail" type="text" value="<%= request.getAttribute("oldEmail") != null ? request.getAttribute("oldEmail") : "" %>" class="form-control form-control-lg rounded-3" id="email">
                                    <%= showFieldError((Map<String, List<String>>) request.getAttribute("fieldErrors"), "txtEmail") %>
                                </div>

                                <div class="mb-3">
                                    <label for="phone" class="form-label fw-semibold">Phone</label>
                                    <div class="text-success" style="margin-bottom: 5px"><span>Phone is required</span></div>
                                    <input name="txtPhone" type="number" value="<%= request.getAttribute("oldPhone") != null ? request.getAttribute("oldPhone") : "" %>" class="form-control form-control-lg rounded-3" id="phone">
                                    <%= showFieldError((Map<String, List<String>>) request.getAttribute("fieldErrors"), "txtPhone") %>
                                </div>

                                <div class="mb-3">
                                    <label for="address" class="form-label fw-semibold">Address</label>
                                    <div class="text-success" style="margin-bottom: 5px"><span>Address must be at least 5 characters</span></div>
                                    <input name="txtAddress" type="text" value="<%= request.getAttribute("oldAddress") != null ? request.getAttribute("oldAddress") : "" %>" class="form-control form-control-lg rounded-3" id="address">
                                    <%= showFieldError((Map<String, List<String>>) request.getAttribute("fieldErrors"), "txtAddress") %>
                                </div>

                                <button name="action" value="REGISTER" type="submit" class="btn btn-success w-100 py-2 fs-5 rounded-3">Register</button>
                            </form>
                        </div>
                    </div>
                </div>
            </main>
        </div>

        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="<%= request.getContextPath() %>/js/register.js" type="text/javascript"></script>
    </body>
</html> 