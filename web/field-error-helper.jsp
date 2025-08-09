<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%! 
    public String showFieldError(Map<String, List<String>> errors, String field) {
        if (errors != null && errors.containsKey(field)) {
            return "<div class='text-danger'>" + errors.get(field).get(0) + "</div>";
        }
        return "";
    }
%>
