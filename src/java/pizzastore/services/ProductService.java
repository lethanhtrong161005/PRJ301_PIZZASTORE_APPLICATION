package pizzastore.services;

import jakarta.mail.internet.ParseException;
import jakarta.servlet.http.Part;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import pizzastore.dao.CategoriesDAO;
import pizzastore.dao.OrderDetailDAO;
import pizzastore.dao.ProductDAO;
import pizzastore.dao.SupplierDAO;
import pizzastore.dto.response.BaseResponse;
import pizzastore.dto.response.ProductSalesReportResponse;
import pizzastore.model.Category;
import pizzastore.model.Product;
import pizzastore.model.ProductSalesReport;
import pizzastore.model.Supplier;
import pizzastore.utils.Base64Utils;

public class ProductService implements I_ProductService {

    private ProductDAO productDAO = new ProductDAO();
    private OrderDetailDAO oderDetailDAO = new OrderDetailDAO();
    private CategoriesDAO categoriesDAO = new CategoriesDAO();
    private SupplierDAO supplierDAO = new SupplierDAO();

    private FileUploadService fileUploadService = new FileUploadService();

    @Override
    public BaseResponse<List<Product>> getAll() {
        List<Product> products = productDAO.findAll();
        BaseResponse<List<Product>> response = new BaseResponse<>();

        if (products == null || products.isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Product list is empty!");
            response.setData(null);
        } else {
            response.setSuccess(true);
            response.setData(products);
        }
        return response;
    }

    @Override
    public BaseResponse<Product> getById(String id) {
        BaseResponse<Product> response = new BaseResponse<>();

        if (id == null || id.trim().isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Product ID is required");
            return response;
        }

        try {
            int productId = Integer.parseInt(id.trim());
            Product product = productDAO.findById(productId);

            if (product == null) {
                response.setSuccess(false);
                response.addMessage("Product not found");
            } else {
                response.setSuccess(true);
                response.setData(product);
            }
        } catch (NumberFormatException e) {
            response.setSuccess(false);
            response.addMessage("Product ID must be a number");
        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("Internal server error: " + e.getMessage());
        }

        return response;

    }

    @Override
    public BaseResponse<Void> delete(String id) {
        BaseResponse<Void> response = new BaseResponse<>();

        if (id == null || id.trim().isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Product ID is required");
        } else {
            try {
                int productId = Integer.parseInt(id.trim());

                if (productDAO.deleteById(productId)) {
                    response.setSuccess(true);
                    response.addMessage("Product deleted (soft delete) successfully!");
                } else {
                    response.setSuccess(false);
                    response.addMessage("Product not found or could not be deleted.");
                }

            } catch (NumberFormatException e) {
                response.setSuccess(false);
                response.addMessage("Invalid Product ID format.");
            } catch (Exception e) {
                response.setSuccess(false);
                response.addMessage("Internal error: " + e.getMessage());
            }
        }

        return response;
    }

    @Override
    public BaseResponse<HashMap<String, List<String>>> insert(
            String productName,
            String supplierIdStr,
            String categoryIdStr,
            String quantityPerUnit,
            String unitPriceStr,
            Part productImage,
            String description,
            String isPizzaOfTheWeekStr,
            String uploadDirRealPath
    ) {
        BaseResponse<HashMap<String, List<String>>> response = new BaseResponse<>();
        HashMap<String, List<String>> fieldErrors = new HashMap<>();
        boolean hasError = false;

        // Validate Product Name
        if (productName == null || productName.trim().isEmpty()) {
            hasError = true;
            fieldErrors.put("productName", Arrays.asList("Product name is required."));
        }

        // Parse and validate supplierId
        int supplierId = 0;
        Supplier supplier = null;
        try {
            supplierId = Integer.parseInt(supplierIdStr);
            supplier = supplierDAO.findById(supplierId);
            if (supplier == null) {
                hasError = true;
                fieldErrors.put("supplierId", Arrays.asList("Supplier is invalid or not found."));
            }
        } catch (NumberFormatException e) {
            hasError = true;
            fieldErrors.put("supplierId", Arrays.asList("Supplier ID is required."));
        }

        // Parse and validate categoryId
        int categoryId = 0;
        Category category = null;
        try {
            categoryId = Integer.parseInt(categoryIdStr);
            category = categoriesDAO.findById(categoryId);
            if (category == null) {
                hasError = true;
                fieldErrors.put("categoryId", Arrays.asList("Category is invalid or not found."));
            }
        } catch (NumberFormatException e) {
            hasError = true;
            fieldErrors.put("categoryId", Arrays.asList("Category ID is required."));
        }

        // Validate Quantity Per Unit
        if (quantityPerUnit == null || quantityPerUnit.trim().isEmpty()) {
            hasError = true;
            fieldErrors.put("quantityPerUnit", Arrays.asList("Quantity per unit is required."));
        }

        // Parse and validate Unit Price
        double unitPrice = 0;
        try {
            unitPrice = Double.parseDouble(unitPriceStr);
            if (unitPrice < 0) {
                hasError = true;
                fieldErrors.put("unitPrice", Arrays.asList("Unit price must be non-negative."));
            }
        } catch (NumberFormatException e) {
            hasError = true;
            fieldErrors.put("unitPrice", Arrays.asList("Unit price is required."));
        }

        // Validate Description
        if (description == null || description.trim().isEmpty()) {
            hasError = true;
            fieldErrors.put("description", Arrays.asList("Description is required."));
        }

        // Parse boolean
        boolean isPizzaOfTheWeek = Boolean.parseBoolean(isPizzaOfTheWeekStr);

        // Validate and Upload Image
        BaseResponse<String> imageResponse = fileUploadService.uploadProductImage(productImage, uploadDirRealPath);
        if (!imageResponse.isSuccess()) {
            hasError = true;
            fieldErrors.put("productImage", imageResponse.getMessages());
        }

        if (hasError) {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Validation failed. Please correct the errors."));
            response.setData(fieldErrors);
            return response;
        }

        // Build Product object
        String savedFileName = imageResponse.getData();
        Product product = new Product();
        product.setProductName(productName.trim());
        product.setSupplier(supplier);
        product.setCategory(category);
        product.setQuantityPerUnit(quantityPerUnit.trim());
        product.setUnitPrice(unitPrice);
        product.setProductImage(savedFileName);
        product.setDescription(description.trim());
        product.setIsPizzaOfTheWeek(isPizzaOfTheWeek);
        product.setStatus(true);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        boolean inserted = productDAO.add(product);

        if (inserted) {
            response.setSuccess(true);
            response.setMessages(Arrays.asList("Product created successfully."));
            response.setData(null);
        } else {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Failed to create product. Please try again later."));
        }

        return response;
    }

    @Override
    public BaseResponse<HashMap<String, List<String>>> edit(int productId,
            String productName, int supplierId, int categoryId,
            String quantityPerUnit, double unitPrice, Part productImage,
            String description, boolean isPizzaOfTheWeek, boolean isStatus,
            String uploadDirPath) {

        BaseResponse<HashMap<String, List<String>>> response = new BaseResponse<>();
        HashMap<String, List<String>> fieldErrors = new HashMap<>();
        boolean hasError = false;

        Product existing = productDAO.findById(productId);
        if (existing == null) {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Product not found."));
            return response;
        }

        if (productName == null || productName.trim().isEmpty()) {
            productName = existing.getProductName();
        }

        Supplier supplier = supplierDAO.findById(supplierId);
        if (supplier == null) {
            supplier = existing.getSupplier();
            if (supplier == null) {
                fieldErrors.put("supplierId", Arrays.asList("Supplier not found."));
                hasError = true;
            }
        }

        Category category = categoriesDAO.findById(categoryId);
        if (category == null) {
            category = existing.getCategory();
            if (category == null) {
                fieldErrors.put("categoryId", Arrays.asList("Category not found."));
                hasError = true;
            }
        }

        if (quantityPerUnit == null || quantityPerUnit.trim().isEmpty()) {
            quantityPerUnit = existing.getQuantityPerUnit(); // fallback
        }

        if (unitPrice < 0) {
            fieldErrors.put("unitPrice", Arrays.asList("Unit price must be non-negative."));
            hasError = true;
        }

        if (description == null || description.trim().isEmpty()) {
            description = existing.getDescription();
        }

        String savedFileName = existing.getProductImage();
        if (productImage != null && productImage.getSize() > 0) {
            BaseResponse<String> imageResponse = fileUploadService.uploadProductImage(productImage, uploadDirPath);
            if (!imageResponse.isSuccess()) {
                fieldErrors.put("productImage", imageResponse.getMessages());
                hasError = true;
            } else {
                savedFileName = imageResponse.getData(); // ảnh mới
            }
        }

        if (hasError) {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Validation failed."));
            response.setData(fieldErrors);
            return response;
        }

        existing.setProductName(productName.trim());
        existing.setSupplier(supplier);
        existing.setCategory(category);
        existing.setQuantityPerUnit(quantityPerUnit.trim());
        existing.setUnitPrice(unitPrice);
        existing.setDescription(description.trim());
        existing.setIsPizzaOfTheWeek(isPizzaOfTheWeek);
        existing.setStatus(isStatus);
        existing.setProductImage(savedFileName);
        existing.setUpdatedAt(LocalDateTime.now());

        boolean updated = productDAO.update(existing);
        if (updated) {
            response.setSuccess(true);
            response.setMessages(Arrays.asList("Product updated successfully."));
        } else {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Failed to update product."));
        }

        return response;
    }

    @Override
    public BaseResponse<List<Product>> getAllWithIsStatus() {
        List<Product> result = productDAO
                .findAll()
                .stream()
                .filter(Product::isStatus)
                .collect(Collectors.toList());
        BaseResponse<List<Product>> response = new BaseResponse<>();
        if (result == null || result.isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Product list is empty!");
        } else {
            response.setSuccess(true);
            response.setData(result);
        }
        return response;
    }

    @Override
    public BaseResponse<List<Product>> searchProducts(String name, String minPriceStr, String maxPriceStr) {

        name = Base64Utils.decode(name);
        minPriceStr = Base64Utils.decode(minPriceStr);
        maxPriceStr = Base64Utils.decode(maxPriceStr);

        BaseResponse<List<Product>> response = new BaseResponse<>();
        Float minPrice = (minPriceStr != null && !minPriceStr.isEmpty()) ? Float.parseFloat(minPriceStr) : null;
        Float maxPrice = (maxPriceStr != null && !maxPriceStr.isEmpty()) ? Float.parseFloat(maxPriceStr) : null;

        if ((name == null || name.trim().isEmpty()) && minPrice == null && maxPrice == null) {
            response.setSuccess(false);
            response.addMessage("Please enter at least one condition.");
            return response;
        }

        List<Product> result = productDAO.searchProducts(name, minPrice, maxPrice);
        if (result == null || result.isEmpty()) {
            response.setSuccess(false);
            response.addMessage("No matching products found.");
        } else {
            response.setSuccess(true);
            response.setData(result);
        }

        return response;
    }

    @Override
    public BaseResponse<ProductSalesReportResponse> getSalesByProduct(String startDateStr, String endDateStr) {
        BaseResponse<ProductSalesReportResponse> response = new BaseResponse<>();

        try {
            
            if(startDateStr == null || startDateStr.isEmpty() || endDateStr == null || endDateStr.isEmpty()){
                response.setSuccess(false);
                response.addMessage("Please fill in both !");
                return response;
            }
        
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = sdf.parse(startDateStr);
            Date endDate = sdf.parse(endDateStr);

         
            if (startDate.after(endDate)) {
                response.setSuccess(false);
                response.addMessage("Start date must be before or equal to end date.");
                return response;
            }

           
            
            List<ProductSalesReport> reports = productDAO.getSalesByProduct(startDate, endDate);

          
            int totalQuantity = reports.stream().mapToInt(ProductSalesReport::getTotalQuantity).sum();
            double totalRevenue = reports.stream().mapToDouble(ProductSalesReport::getTotalRevenue).sum();

            ProductSalesReportResponse reportResponse = new ProductSalesReportResponse();
            reportResponse.setItems(reports);
            reportResponse.setTotalQuantity(totalQuantity);
            reportResponse.setTotalRevenue(totalRevenue);

            response.setSuccess(true);
            response.setData(reportResponse);
            response.addMessage("Sales report generated successfully.");

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("An unexpected error occurred while generating sales report.");
      
        }

        return response;
    }

    @Override
    public BaseResponse<List<Product>> getProductWithCategoryId(String id) {
        List<Product> products = productDAO.findByCategoryId(Integer.parseInt(id.trim()));
        BaseResponse<List<Product>> response = new BaseResponse<>();

        if (products == null || products.isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Product list is empty!");
            response.setData(null);
        } else {
            response.setSuccess(true);
            response.setData(products);
        }
        return response;
    }

   

}
