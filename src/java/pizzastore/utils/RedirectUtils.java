package pizzastore.utils;

import java.util.List;

public class RedirectUtils {

    public static String buildRedirectURL(String contextPath, String path, List<String> messages, String type) {
        String msg = String.join(", ", messages);
        return buildRedirectURL(contextPath, path, msg, type);
    }

    public static String buildRedirectURL(String contextPath, String path, String message, String type) {
        String base64Message = Base64Utils.encode(message);
        String base64Type = Base64Utils.encode(type);
        return contextPath + path + "?messages=" + base64Message + "&type=" + base64Type;
    }
    
}
