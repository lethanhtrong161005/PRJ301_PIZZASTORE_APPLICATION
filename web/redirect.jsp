<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.utils.Const" %>
<%
    String url = request.getContextPath() + Const.HOME_URL;
    response.sendRedirect(url);
%>
