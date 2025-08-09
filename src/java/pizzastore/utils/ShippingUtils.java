package pizzastore.utils;

public class ShippingUtils {

    public static double calculateFreight(double total) {
        if (total >= 300000) {
            return 0.0; 
        } else if (total >= 200000) {
            return 15000.0; 
        } else if (total >= 100000) {
            return 20000.0;
        } else {
            return 30000.0;
        }
    }
}
