
package pizzastore.services;

import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;

public interface I_AccountService {
    BaseResponse<HashMap<String, List<String>>> register(String userName, String password, String fullName, String email, String phone, String address);
}
