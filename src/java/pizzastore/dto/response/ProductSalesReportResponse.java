package pizzastore.dto.response;

import java.util.List;
import pizzastore.model.ProductSalesReport;

public class ProductSalesReportResponse {

    private List<ProductSalesReport> items;
    private int totalQuantity;
    private double totalRevenue;

    public ProductSalesReportResponse() {
        
    }

    public ProductSalesReportResponse(List<ProductSalesReport> items, int totalQuantity, double totalRevenue) {
        this.items = items;
        this.totalQuantity = totalQuantity;
        this.totalRevenue = totalRevenue;
    }

    public List<ProductSalesReport> getItems() {
        return items;
    }

    public void setItems(List<ProductSalesReport> items) {
        this.items = items;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
}
