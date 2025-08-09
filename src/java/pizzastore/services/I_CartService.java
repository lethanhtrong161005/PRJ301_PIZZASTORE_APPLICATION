
package pizzastore.services;

import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Cart;

public interface I_CartService {
    
    BaseResponse<Cart> addToCart(String productId, Cart cart);
    
    BaseResponse<Cart> editCart(String productId, String quantityStr, Cart cart);
    
    BaseResponse<Cart> removeFromCart(String productId, Cart cart);
    
}
