package pizzastore.services;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import pizzastore.dao.CategoriesDAO;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Category;

public class CategoriesService implements I_CategoriesService {

    private CategoriesDAO categoriesDAO = new CategoriesDAO();

    @Override
    public BaseResponse<List<Category>> getAll() {
        List<Category> categories = categoriesDAO.findAll();
        BaseResponse<List<Category>> response = new BaseResponse<>();

        if (categories == null && categories.isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Categories is empty !");
        } else {
            response.setSuccess(true);
            response.setData(categories);
        }

        return response;
    }

    @Override
    public BaseResponse<HashMap<String, List<String>>> insert(String categoryName, String description, String txtStatus) {
        BaseResponse<HashMap<String, List<String>>> response = new BaseResponse<HashMap<String, List<String>>>();
        HashMap<String, List<String>> fieldErrors = new HashMap<String, List<String>>();
        boolean hasError = false;

        // Validate Category Name
        if (categoryName == null || categoryName.trim().isEmpty()) {
            hasError = true;
            fieldErrors.put("categoryName", Arrays.asList("Category name is required."));
        }

        // Validate Description
        if (description == null || description.trim().isEmpty()) {
            hasError = true;
            fieldErrors.put("description", Arrays.asList("Description is required."));
        }

        boolean status = "true".equalsIgnoreCase(txtStatus);

        // Nếu có lỗi validate
        if (hasError) {
            response.setSuccess(false);
            response.setData(fieldErrors);
            response.setMessages(Arrays.asList("Please fix the errors below."));
            return response;
        }

        Category category = new Category();
        category.setCategoryName(categoryName.trim());
        category.setDescription(description.trim());
        category.setStatus(status);

        boolean added = categoriesDAO.add(category);
        if (added) {
            response.setSuccess(true);
            response.setMessages(Arrays.asList("Category added successfully."));
        } else {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Failed to add category."));
        }

        return response;
    }

    @Override
    public BaseResponse<HashMap<String, List<String>>> update(
            String idStr, String categoryName, String description, String txtStatus) {

        BaseResponse<HashMap<String, List<String>>> response = new BaseResponse<HashMap<String, List<String>>>();
        HashMap<String, List<String>> fieldErrors = new HashMap<String, List<String>>();

        int id = -1;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            fieldErrors.put("id", Arrays.asList("Invalid category ID."));
            response.setSuccess(false);
            response.setData(fieldErrors);
            response.setMessages(Arrays.asList("Please fix the errors below."));
            return response;
        }

        Category old = categoriesDAO.findById(id);
        if (old == null) {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Category not found."));
            return response;
        }

        String newName = old.getCategoryName();
        if (categoryName != null) {
            categoryName = categoryName.trim();
            if (!categoryName.isEmpty() && !categoryName.equals(old.getCategoryName())) {
                newName = categoryName;
            }
        }

        String newDescription = old.getDescription();
        if (description != null) {
            description = description.trim();
            if (!description.isEmpty() && !description.equals(old.getDescription())) {
                newDescription = description;
            }
        }

        boolean newStatus = old.isStatus();
        if (txtStatus != null) {
            boolean parsed = txtStatus.equalsIgnoreCase("true");
            if (parsed != old.isStatus()) {
                newStatus = parsed;
            }
        }

        Category updated = new Category();
        updated.setCategoryId(id);
        updated.setCategoryName(newName);
        updated.setDescription(newDescription);
        updated.setStatus(newStatus);

        boolean success = categoriesDAO.update(updated);
        if (success) {
            response.setSuccess(true);
            response.setMessages(Arrays.asList("Category updated successfully."));
        } else {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Failed to update category."));
        }

        return response;
    }

    @Override
    public BaseResponse<Void> delete(String idStr) {
        BaseResponse<Void> response = new BaseResponse<>();

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Invalid category ID."));
            return response;
        }

        Category category = categoriesDAO.findById(id);
        if (category == null) {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Category not found."));
            return response;
        }

        category.setStatus(false); 
        boolean success = categoriesDAO.update(category);

        if (success) {
            response.setSuccess(true);
            response.setMessages(Arrays.asList("Category deleted successfully."));
        } else {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Failed to delete category."));
        }

        return response;
    }

    @Override
    public BaseResponse<List<Category>> getAllWithSale() {
        List<Category> categories = categoriesDAO.findAll().stream()
            .filter(Category::isStatus) 
            .collect(Collectors.toList());
        BaseResponse<List<Category>> response = new BaseResponse<>();

        if (categories == null && categories.isEmpty()) {
            response.setSuccess(false);
            response.addMessage("Categories is empty !");
        } else {
            response.setSuccess(true);
            response.setData(categories);
        }

        return response;
    }

}
