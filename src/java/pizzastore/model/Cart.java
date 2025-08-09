package pizzastore.model;

import java.util.HashMap;

public class Cart {

    private HashMap<String, CartItem> cart;

    public Cart() {
    }

    public Cart(HashMap<String, CartItem> cart) {
        this.cart = cart;
    }

    public HashMap<String, CartItem> getCart() {
        return cart;
    }

    public void setCart(HashMap<String, CartItem> cart) {
        this.cart = cart;
    }

    public boolean add(CartItem c) {
        if (this.cart == null) {
            cart = new HashMap<>();
        }

        String productIdKey = String.valueOf(c.getProduct().getProductId());
        if (this.cart.containsKey(productIdKey)) {
            CartItem existingItem = this.cart.get(productIdKey);
            int updatedQuantity = existingItem.getQuantity() + c.getQuantity();
            existingItem.setQuantity(updatedQuantity);
        } else {
            this.cart.put(productIdKey, c);
        }
        return true;
    }

    public boolean update(String productId, int quantity) {
        if (cart == null || !cart.containsKey(productId)) {
            return false;
        }

        if (quantity <= 0) {
            cart.remove(productId);
        } else {
            cart.get(productId).setQuantity(quantity);
        }
        return true;
    }

    public boolean remove(String productId) {
        if (cart == null || !cart.containsKey(productId)) {
            return false;
        }
        cart.remove(productId);
        return true;
    }

    public int size() {
        if (cart == null) {
            return 0;
        }
        return cart.size();
    }

}
