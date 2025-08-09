
package pizzastore.services;

import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Supplier;

public interface I_SupplierService {
    BaseResponse<List<Supplier>> getAll();
    
    BaseResponse<HashMap<String, List<String>>> add(String name, String address, String phone, String statusStr);
    
    BaseResponse<Void> update(String idStr, String name, String address, String phone, String statusStr);
    
    BaseResponse<Void> delete(String idStr);
}
