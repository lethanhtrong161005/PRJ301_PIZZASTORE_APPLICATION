
package pizzastore.utils;

import java.io.UnsupportedEncodingException;
import java.util.Base64;

public class Base64Utils {

   
    public static String encode(String input) {
        if (input == null) {
            return "";
        }
        try {
            return Base64.getUrlEncoder().encodeToString(input.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            return "";
        }
    }

    public static String decode(String encodedInput) {
        if (encodedInput == null) {
            return null;
        }
        try {
            byte[] decoded = Base64.getUrlDecoder().decode(encodedInput);
            return new String(decoded, "UTF-8");
        } catch (Exception e) {
            return null;
        }
    }
}
