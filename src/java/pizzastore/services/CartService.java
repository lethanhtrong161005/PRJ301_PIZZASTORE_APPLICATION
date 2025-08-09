package pizzastore.services;

import pizzastore.dto.response.BaseResponse;
import pizzastore.dao.ProductDAO;
import pizzastore.model.Cart;
import pizzastore.model.CartItem;
import pizzastore.model.Product;

public class CartService implements I_CartService {

    private ProductDAO productDAO = new ProductDAO();

    @Override
    public BaseResponse<Cart> addToCart(String productId, Cart cart) {
        BaseResponse<Cart> response = new BaseResponse<>();

        Product p = productDAO.findById(Integer.parseInt(productId.trim()));
        if (p == null) {
            response.setSuccess(false);
            response.addMessage("Product not found");
            return response;
        }

        if (cart == null) {
            cart = new Cart();
        }

        CartItem item = new CartItem(p, 1);
        boolean added = cart.add(item);

        if (added) {
            response.setSuccess(true);
            response.setData(cart);
            response.addMessage("Added to cart");
        } else {
            response.setSuccess(false);
            response.addMessage("Failed to add to cart");
        }

        return response;
    }

    @Override
    public BaseResponse<Cart> editCart(String productId, String quantityStr, Cart cart) {
        BaseResponse<Cart> response = new BaseResponse<>();

        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr.trim());
        } catch (NumberFormatException e) {
            return response.buildErrorResponse("Invalid quantity");
        }

        if (cart == null || cart.getCart() == null || !cart.getCart().containsKey(productId)) {
            return response.buildErrorResponse("Product not found in cart");
        }

        boolean updated = cart.update(productId, quantity);

        if (!updated) {
            return response.buildErrorResponse("Failed to update cart");
        }

        response.setSuccess(true);
        response.setData(cart);
        response.addMessage("Cart updated successfully");
        return response;
    }

    @Override
    public BaseResponse<Cart> removeFromCart(String productId, Cart cart) {
        BaseResponse<Cart> response = new BaseResponse<>();

        if (cart == null || cart.getCart() == null || !cart.getCart().containsKey(productId)) {
            return response.buildErrorResponse("Product not found in cart");
        }

        boolean removed = cart.remove(productId);

        if (!removed) {
            return response.buildErrorResponse("Failed to remove product from cart");
        }

        response.setSuccess(true);
        response.setData(cart);
        response.addMessage("Product removed from cart");
        return response;
    }

}
