package pizzastore.services;

import pizzastore.dao.AccountDAO;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Account;

public class LoginService {

    private AccountDAO accountDAO = new AccountDAO();

    public BaseResponse<Account> login(String userName, String password) {
        BaseResponse<Account> response = new BaseResponse<>();
        boolean success = false;
        String message = "";
        Account data = null;

        if (userName == null || password == null || userName.trim().isEmpty() || password.trim().isEmpty()) {
            message = "Please enter both username and password.";
        } else {
            userName = userName.trim();
            password = password.trim();
            Account account = accountDAO.findByUserName(userName);

            if (account == null) {
                message = "Account does not exist.";
            } else if (!password.equals(account.getPassword())) {
                message = "Incorrect password.";
            } else if (!account.isStatus()) {
                message = "This account is inactive or has been locked.";
            } else {
                success = true;
                message = "Login successful.";
                data = account;
            }
        }

        response.setSuccess(success);
        response.addMessage(message);
        response.setData(data);
        return response;
    }

}
