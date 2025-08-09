
package pizzastore.dao;

import pizzastore.model.Account;

public interface I_AccountDAO {
    
    Account findByUserName(String userName);
    
    boolean existsByEmail(String email);
    
    boolean add(Account account);
}
