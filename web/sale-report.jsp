<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="pizzastore.utils.Const" %>
<%@ page import="pizzastore.utils.Base64Utils" %>
<%@ page import="pizzastore.model.ProductSalesReport" %>
<%@ page import="pizzastore.dto.response.ProductSalesReportResponse" %>
<jsp:include page="/message.jsp" />
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Sales Report</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <link href="<%= request.getContextPath() %>/css/header-footer.css" rel="stylesheet" type="text/css"/>
        <link href="<%= request.getContextPath() %>/css/sales-report.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="/header.jsp" />

        <!-- Main Content -->
        <div class="bg-content d-flex flex-column flex-grow-1" style="min-height: 0;">
            <main class="flex-grow-1" style="margin-left: 20px; margin-right: 20px;">
                <h1 style="margin-top:30px;">Sales Report</h1>
                <form action="<%= request.getContextPath() %><%=Const.ADMIN_SALE_REPORT_URL%>" method="GET" class="row g-3 align-items-end mb-4" id="reportForm">
                    <div class="col-auto">
                        <label for="startDate" class="form-label">Start Date</label>
                        <input name="startDate" type="date" class="form-control" id="startDate" required>
                    </div>
                    <div class="col-auto">
                        <label for="endDate" class="form-label">End Date</label>
                        <input name="endDate" type="date" class="form-control" id="endDate" required>
                    </div>
                    <div class="col-auto">
                        <button name="action" value="SALE_REPORT" type="submit" class="btn btn-primary">View Report</button>
                    </div>
                </form>
                <div class="table-responsive">
                    <table class="table table-hover align-middle" id="salesTable">
                        <thead>
                            <tr>
                                <th>Product</th>
                                <th>Total Quantity</th>
                                <th>Total Revenue</th>
                            </tr>
                        </thead>
                        <%
                            ProductSalesReportResponse report = (ProductSalesReportResponse) request.getAttribute("sale");
                        %>
                        <tbody>
                            <%
                                if (report != null && report.getItems() != null) {
                                    for (ProductSalesReport item : report.getItems()) {
                            %>
                            <tr>
                                <td><%= item.getProductName() %></td>
                                <td><%= item.getTotalQuantity() %></td>
                                <td><%= String.format("%,.0f", item.getTotalRevenue()) %> VNĐ</td>
                            </tr>
                            <%
                                    }
                                } else {
                            %>
                            <tr>
                                <td colspan="3">No data available.</td>
                            </tr>
                            <%
                                }
                            %>
                        </tbody>
                        <tfoot>
                            <%
                                if (report != null) {
                            %>
                            <tr>
                                <th>Total</th>
                                <th><%= report.getTotalQuantity() %></th>
                                <th><%= String.format("%,.0f", report.getTotalRevenue()) %> VNĐ</th>
                            </tr>
                            <%
                                }
                            %>
                        </tfoot>
                    </table
                </div>
            </main>
            <div style="height:40px;"></div>
        </div>
        <!-- Footer -->
        <jsp:include page="/footer.jsp" />
    </body>
</html> 
