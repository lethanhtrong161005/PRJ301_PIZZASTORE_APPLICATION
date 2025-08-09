
package pizzastore.utils;

public interface RegexUtils {

    public static final String USERNAME = "^[a-zA-Z0-9_]{5,20}$";
    
    public static final String PASSWORD = "^.{6,}$";
    
    public static final String FULLNAME = "^[a-zA-ZÀ-ỹ\\s]{2,100}$";
    
    public static final String EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";
    
    public static final String PHONE = "^0[0-9]{9}$";
    
    public static final String ADDRESS = "^.{5,}$";
        
}
