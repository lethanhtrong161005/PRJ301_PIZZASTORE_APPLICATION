package pizzastore.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import pizzastore.dao.AccountDAO;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Account;
import pizzastore.utils.Const;
import pizzastore.utils.EmailUtils;
import pizzastore.utils.FileUtils;
import pizzastore.utils.RegexUtils;

public class AccountService implements I_AccountService {

    private AccountDAO accountDAO = new AccountDAO();

    @Override
    public BaseResponse<HashMap<String, List<String>>> register(String userName, String password, String fullName, String email, String phone, String address) {
        BaseResponse<HashMap<String, List<String>>> response = new BaseResponse<>();
        HashMap<String, List<String>> fieldErrors = new HashMap<>();

        validateField(userName, "txtUserName", "Username is required",
                "Username must be 5–20 characters, only letters, digits or _", RegexUtils.USERNAME, fieldErrors);

        validateField(password, "txtPassword", "Password is required",
                "Password must be at least 6 characters", RegexUtils.PASSWORD, fieldErrors);

        validateField(fullName, "txtFullName", "Full name is required",
                "Full name is invalid", RegexUtils.FULLNAME, fieldErrors);

        validateField(email, "txtEmail", "Email is required",
                "Invalid email format", RegexUtils.EMAIL, fieldErrors);

        validateField(phone, "txtPhone", "Phone is required",
                "Invalid phone number", RegexUtils.PHONE, fieldErrors);

        validateField(address, "txtAddress", "Address is required",
                "Address must be at least 5 characters", RegexUtils.ADDRESS, fieldErrors);

        if (accountDAO.findByUserName(userName.trim()) != null) {
            addError(fieldErrors, "txtUserName", "Username is already taken");
        }

        if (accountDAO.existsByEmail(email.trim())) {
            addError(fieldErrors, "txtEmail", "Email is already registered");
        }

        if (!fieldErrors.isEmpty()) {
            response.setSuccess(false);
            response.setData(fieldErrors);
            response.addMessage("Invalid input data");
            return response;
        }

        Account acc = new Account();
        acc.setUserName(userName.trim());
        acc.setPassword(password); 
        acc.setFullName(fullName.trim());
        acc.setEmail(email.trim());
        acc.setPhone(phone.trim());
        acc.setAddress(address.trim());
        acc.setType(2);
        acc.setStatus(true);

        boolean created = accountDAO.add(acc);

        if (created) {
            response.setSuccess(true);
            response.addMessage("Account created successfully");

            try {
                String html = FileUtils.readHtmlTemplate(Const.TEMPLATES_EMAIL_PATH);
                html = html.replace("${fullName}", fullName);
                EmailUtils.sendHtmlEmail(email, "Welcome to PizzaStore!", html);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            response.setSuccess(false);
            response.addMessage("Failed to create account due to system error");
        }

        return response;
    }

    private void validateField(String value, String fieldKey, String emptyMsg, String invalidMsg,
            String regex, HashMap<String, List<String>> errors) {
        if (value == null || value.trim().isEmpty()) {
            addError(errors, fieldKey, emptyMsg);
        } else if (!value.matches(regex)) {
            addError(errors, fieldKey, invalidMsg);
        }
    }

    private void addError(HashMap<String, List<String>> map, String key, String message) {
        List<String> list = map.get(key);
        if (list == null) {
            list = new ArrayList<>();
            map.put(key, list);
        }
        list.add(message);
    }

}
