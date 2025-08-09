package pizzastore.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import pizzastore.dao.SupplierDAO;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Supplier;

public class SupplierService implements I_SupplierService {

    private SupplierDAO supplierDAO = new SupplierDAO();

    @Override
    public BaseResponse<List<Supplier>> getAll() {
        List<Supplier> suppliers = supplierDAO.findAll();
        BaseResponse<List<Supplier>> response = new BaseResponse<>();

        if (suppliers != null && !suppliers.isEmpty()) {
            response.setSuccess(true);
            response.setData(suppliers);
        } else {
            response.setSuccess(false);
            response.addMessage("Supplier is empty !");
        }

        return response;
    }

    @Override
    public BaseResponse<HashMap<String, List<String>>> add(String name, String address, String phone, String statusStr) {
        BaseResponse<HashMap<String, List<String>>> response = new BaseResponse<HashMap<String, List<String>>>();
        HashMap<String, List<String>> errors = new HashMap<String, List<String>>();

        if (name == null || name.trim().isEmpty()) {
            if (!errors.containsKey("companyName")) {
                errors.put("companyName", new ArrayList<String>());
            }
            errors.get("companyName").add("Company name is required.");
        }

        if (address == null || address.trim().isEmpty()) {
            if (!errors.containsKey("address")) {
                errors.put("address", new ArrayList<String>());
            }
            errors.get("address").add("Address is required.");
        }

        if (phone == null || phone.trim().isEmpty()) {
            if (!errors.containsKey("phone")) {
                errors.put("phone", new ArrayList<String>());
            }
            errors.get("phone").add("Phone is required.");
        }

        if (!errors.isEmpty()) {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Please fix the errors below."));
            response.setData(errors);
            return response;
        }

        boolean status = "true".equalsIgnoreCase(statusStr);

        Supplier supplier = new Supplier();
        supplier.setCompanyName(name.trim());
        supplier.setAddress(address.trim());
        supplier.setPhone(phone.trim());
        supplier.setStatus(status);

        boolean success = supplierDAO.add(supplier);
        if (success) {
            response.setSuccess(true);
            response.setMessages(Arrays.asList("Supplier added successfully."));
        } else {
            response.setSuccess(false);
            response.setMessages(Arrays.asList("Failed to add supplier."));
        }

        return response;
    }

    @Override
    public BaseResponse<Void> update(String idStr, String name, String address, String phone, String statusStr) {
        BaseResponse<Void> response = new BaseResponse<>();

        int id = -1;
        try {
            id = Integer.parseInt(idStr);
        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("Invalid supplier ID.");
            return response;
        }

        try {
            Supplier old = supplierDAO.findById(id);
            if (old == null) {
                response.setSuccess(false);
                response.addMessage("Supplier not found.");
                return response;
            }

            boolean changed = false;

            if (name != null && !name.trim().isEmpty() && !name.trim().equals(old.getCompanyName())) {
                old.setCompanyName(name.trim());
                changed = true;
            }

            if (address != null && !address.trim().isEmpty() && !address.trim().equals(old.getAddress())) {
                old.setAddress(address.trim());
                changed = true;
            }

            if (phone != null && !phone.trim().isEmpty() && !phone.trim().equals(old.getPhone())) {
                old.setPhone(phone.trim());
                changed = true;
            }

            boolean newStatus = "true".equalsIgnoreCase(statusStr);
            if (newStatus != old.isStatus()) {
                old.setStatus(newStatus);
                changed = true;
            }

            if (!changed) {
                response.setSuccess(true);
                response.addMessage("No changes detected.");
                return response;
            }

            boolean success = supplierDAO.update(old);
            if (success) {
                response.setSuccess(true);
                response.addMessage("Supplier updated successfully.");
            } else {
                response.setSuccess(false);
                response.addMessage("Failed to update supplier.");
            }

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("Error: " + e.getMessage());
        }

        return response;
    }

    @Override
    public BaseResponse<Void> delete(String idStr) {
        BaseResponse<Void> response = new BaseResponse<>();
        
        int id = -1;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            response.setSuccess(false);
            response.addMessage("Invalid supplier ID.");
            return response;
        }

        try {
            Supplier old = supplierDAO.findById(id);
            if (old == null) {
                response.setSuccess(false);
                response.addMessage("Supplier not found.");
                return response;
            }

            if (!old.isStatus()) {
                response.setSuccess(true);
                response.addMessage("Supplier is already inactive.");
                return response;
            }

            old.setStatus(false); 
            boolean success = supplierDAO.update(old); 

            if (success) {
                response.setSuccess(true);
                response.addMessage("Supplier soft-deleted successfully.");
            } else {
                response.setSuccess(false);
                response.addMessage("Failed to soft-delete supplier.");
            }

        } catch (Exception e) {
            response.setSuccess(false);
            response.addMessage("Error: " + e.getMessage());
        }

        return response;
    }

}
