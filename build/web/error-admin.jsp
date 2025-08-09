<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.utils.Const" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Error - No Permission</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    </head>
    <body>

        <style>
            .error-container {
                min-height: 100vh;
                display: flex;
                flex-direction: column;
                justify-content: center;
                align-items: center;
                background: linear-gradient(135deg, #f8fafc 0%, #ffe5e5 100%);
            }
            .error-icon {
                font-size: 5rem;
                color: #dc3545;
                margin-bottom: 1rem;
            }
            .error-title {
                font-size: 2.5rem;
                font-weight: bold;
                color: #dc3545;
                margin-bottom: 1rem;
            }
            .error-message {
                font-size: 1.25rem;
                color: #333;
                margin-bottom: 2rem;
            }
            .error-btn {
                font-size: 1.1rem;
                padding: 0.75rem 2rem;
                border-radius: 2rem;
                background: #dc3545;
                color: #fff;
                border: none;
                transition: background 0.2s;
            }
            .error-btn:hover {
                background: #b52a37;
                color: #fff;
            }
        </style>
        <div class="error-container">
            <div class="text-center">
                <div class="error-icon">&#9888;</div>
                <div class="error-title">Permission Denied</div>
                <div class="error-message">You do not have permission to access the admin page.</div>
                <a href="<%= request.getContextPath() %><%=Const.HOME_URL%>" class="btn error-btn">Go to Home</a>
            </div>
        </div>
    </body>
</html> 
