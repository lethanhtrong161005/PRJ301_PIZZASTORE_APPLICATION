
package pizzastore.dao;

import java.util.List;
import pizzastore.model.Supplier;

public interface I_SupplierDAO {
    
    List<Supplier> findAll();
    
    Supplier findById(int id);
    
    boolean add(Supplier supplier);
    
    boolean update(Supplier supplier);
}
