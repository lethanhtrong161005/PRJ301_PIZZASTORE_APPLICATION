
package pizzastore.dao;

import java.util.Date;
import java.util.List;
import pizzastore.model.Product;
import pizzastore.model.ProductSalesReport;


public interface I_ProductDAO {
    List<Product> findAll();
    
    List<Product> findByCategoryId(int id);
    
    Product findById(int id);
    
    boolean deleteById(int id);
    
    boolean add(Product product);
    
    boolean update(Product product);
    
    List<Product> searchProducts(String name, Float minPrice, Float maxPrice);
    
    List<ProductSalesReport> getSalesByProduct(Date startDate, Date endDate);
}
