package pizzastore.model.enums;

import java.util.Locale;

public enum OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED,
    FAILED;

    public static OrderStatus fromString(String value) {
        if (value == null) {
            return PENDING;
        }
        try {
            return OrderStatus.valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return PENDING; 
        }
    }
    
}
