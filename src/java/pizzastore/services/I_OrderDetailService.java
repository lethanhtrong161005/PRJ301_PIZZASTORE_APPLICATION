
package pizzastore.services;

import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.dto.response.OrderWithDetails;

public interface I_OrderDetailService {
    
    
    BaseResponse<List<OrderWithDetails>> getAllOrdersWithDetails();
    
    BaseResponse<OrderWithDetails> getOrdersWithDetailsByOrderId(String orderID);
    
    BaseResponse<List<OrderWithDetails>> getOrdersWithDetailsByAccountId(int accountId);
    
    BaseResponse<List<OrderWithDetails>> searchOrderDetailWithOrderIdOrOrderStatus(String orderID, String status);
    
}
