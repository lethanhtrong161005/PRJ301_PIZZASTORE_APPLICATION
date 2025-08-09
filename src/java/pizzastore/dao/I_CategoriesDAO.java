
package pizzastore.dao;

import java.util.List;
import pizzastore.model.Category;

public interface I_CategoriesDAO {
    List<Category> findAll();
    
    Category findById(int id);
    
    boolean add(Category c);
    
    boolean update(Category c);
    
    boolean delete(int categoryId);
    
    
}
