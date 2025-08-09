
package pizzastore.services;

import jakarta.servlet.http.Part;
import pizzastore.dto.response.BaseResponse;

public interface I_FileUploadService {
    BaseResponse<String> uploadProductImage(Part imagePart, String realPathToImages);
}
