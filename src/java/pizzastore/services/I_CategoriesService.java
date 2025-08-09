package pizzastore.services;

import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Category;

public interface I_CategoriesService {

    BaseResponse<List<Category>> getAll();
    
    BaseResponse<List<Category>> getAllWithSale();

    public BaseResponse<HashMap<String, List<String>>> update(
            String idStr, String categoryName, String description, String txtStatus);

    BaseResponse<Void> delete(String idStr);
    
    BaseResponse<HashMap<String, List<String>>> insert(String categoryName, String description, String txtStatus);
}
