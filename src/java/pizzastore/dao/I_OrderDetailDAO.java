package pizzastore.dao;

import java.sql.Connection;
import java.util.List;
import pizzastore.model.CartItem;
import pizzastore.model.OrderDetail;

public interface I_OrderDetailDAO {
    boolean existsOrderDetailByProductId(int productId);
    
    boolean addOrderDetails(int orderId, List<CartItem> items, Connection conn);
    
    List<OrderDetail> getOrderDetailsByOrderId(int orderId);
    
    List<OrderDetail> findByOrderIdOrStatusOrder(Integer orderID, String status);
}
