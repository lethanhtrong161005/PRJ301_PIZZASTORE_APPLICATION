
package pizzastore.dao;

import java.sql.Connection;
import java.util.List;
import pizzastore.model.Order;


public interface I_OrderDAO {
    int addOrderAndReturnId(Order order, Connection conn);
    
    List<Order> findAll();
    
    boolean updateOrder(Order o);
    
    Order findById(int id);
    
    List<Order> findOrderByAccountId(int id);
}
