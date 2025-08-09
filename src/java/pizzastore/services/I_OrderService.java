
package pizzastore.services;

import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.CartItem;
import pizzastore.model.Order;

public interface I_OrderService {
    BaseResponse<Void> createOrder(Order order, List<CartItem> items);
    
    BaseResponse<Void> updateOrder(String orderId, String status);
    
    BaseResponse<Void> updateOrder(String orderId, String status, String newAddress);
}
