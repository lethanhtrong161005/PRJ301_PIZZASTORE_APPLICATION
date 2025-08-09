package pizzastore.dto.response;

import java.util.List;
import pizzastore.model.Order;
import pizzastore.model.OrderDetail;

public class OrderWithDetails {

    private Order order;
    private List<OrderDetail> details;
    private double total;

    public OrderWithDetails() {
    }

    public OrderWithDetails(Order order, List<OrderDetail> details) {
        this.order = order;
        this.details = details;
        this.total = calculateTotal(order, details);
    }

    private double calculateTotal(Order order, List<OrderDetail> details) {
        double sum = 0;
        if (details != null) {
            for (OrderDetail d : details) {
                sum += d.getUnitPrice() * d.getQuantity();
            }
        }
        if (order != null) {
            sum += order.getFreight();
        }
        return sum;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
        this.total = calculateTotal(order, this.details);
    }

    public List<OrderDetail> getDetails() {
        return details;
    }

    public void setDetails(List<OrderDetail> details) {
        this.details = details;
        this.total = calculateTotal(this.order, details);
    }

    public double getTotal() {
        return total;
    }
}
