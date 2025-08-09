<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, 
         java.util.ArrayList, 
         java.util.Arrays, 
         java.util.Base64,
         pizzastore.utils.Base64Utils" %>

<%
    List<String> messages = (List<String>) request.getAttribute("messages");
    String alertType = (String) request.getAttribute("type");

    if ((messages == null || messages.isEmpty()) && request.getParameter("messages") != null) {
        try {
            String decodedMessage = Base64Utils.decode(request.getParameter("messages"));
            String decodedType = Base64Utils.decode(request.getParameter("type"));

            messages = new ArrayList<>(Arrays.asList(decodedMessage.split(",")));
            alertType = decodedType;
        } catch (Exception e) {
            messages = new ArrayList<>();
            messages.add("Failed to decode message.");
            alertType = "danger";
        }
    }
%>
<% if (messages != null && !messages.isEmpty() && alertType != null) { %>
<link href="<%= request.getContextPath() %>/css/message-toast.css" rel="stylesheet" type="text/css"/>
<div id="alert-toast"
     class="alert alert-<%= alertType %> alert-dismissible toast-slide"
     role="alert"
     style="
     position: fixed;
     top: 32px;
     left: 50%;
     transform: translateX(-50%);
     z-index: 9999;
     min-width: 340px;
     max-width: 480px;
     border-radius: 14px;
     box-shadow: 0 8px 32px 0 rgba(102,126,234,0.18);
     font-size: 1rem;
     padding: 18px 24px 18px 60px;
     background: rgba(255,255,255,0.98);
     color: #22223b;
     border-left: 6px solid #764ba2;
     border-top: 1.5px solid #eaf0fb;
     border-right: 1.5px solid #eaf0fb;
     border-bottom: 1.5px solid #eaf0fb;
     animation: toastSlideDown 0.5s cubic-bezier(.4,1.6,.6,1) forwards;
     backdrop-filter: blur(6px);
     "
     >
    <span class="toast-icon">
        <%
            String iconClass = "fa-circle-info";
            String iconColor = "#764ba2";
            if ("success".equals(alertType)) { iconClass = "fa-check-circle"; iconColor = "#38d996"; }
            else if ("danger".equals(alertType)) { iconClass = "fa-triangle-exclamation"; iconColor = "#e74c3c"; }
            else if ("warning".equals(alertType)) { iconClass = "fa-exclamation-circle"; iconColor = "#ffc107"; }
        %>
        <i class="fa <%= iconClass %>" style="color:<%= iconColor %>"></i>
    </span>

    <ul>
        <% for (String msg : messages) { %>
        <li><%= msg.trim() %></li>
            <% } %>
    </ul>
</div>
<script src="<%= request.getContextPath() %>/js/message-toast.js" type="text/javascript"></script>
<% } %>
