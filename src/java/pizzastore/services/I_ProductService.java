package pizzastore.services;

import jakarta.servlet.http.Part;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.dto.response.ProductSalesReportResponse;
import pizzastore.model.Product;

public interface I_ProductService {

    BaseResponse<List<Product>> getAll();

    BaseResponse<Product> getById(String id);

    BaseResponse<Void> delete(String id);

    BaseResponse<HashMap<String, List<String>>> insert(
            String productName,
            String supplierIdStr,
            String categoryIdStr,
            String quantityPerUnit,
            String unitPriceStr,
            Part productImage,
            String description,
            String isPizzaOfTheWeekStr,
            String uploadDirRealPath
    );

    BaseResponse<HashMap<String, List<String>>> edit(
            int productId,
            String productName,
            int supplierId,
            int categoryId,
            String quantityPerUnit,
            double unitPrice,
            Part productImage,
            String description,
            boolean isPizzaOfTheWeek,
            boolean isStatus,
            String uploadDirPath
    );
    
    
    BaseResponse<List<Product>> getAllWithIsStatus();
    
    BaseResponse<List<Product>> getProductWithCategoryId(String id);
    
    BaseResponse<List<Product>> searchProducts(String name, String minPriceStr, String maxPriceStr);
    
    BaseResponse<ProductSalesReportResponse> getSalesByProduct(String startDateStr, String endDateStr);
}
