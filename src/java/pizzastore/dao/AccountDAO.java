package pizzastore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Logger;
import pizzastore.model.Account;
import pizzastore.utils.DBUtils;
import pizzastore.utils.DateTimeUtils;
import pizzastore.utils.QueryUtils;

public class AccountDAO implements I_AccountDAO {

    private static final Logger logger = Logger.getLogger(AccountDAO.class.getName());

    @Override
    public Account findByUserName(String userName) {
        try (
                 Connection connection = DBUtils.getConnection();  PreparedStatement stmt = connection.prepareStatement(QueryUtils.FIND_BY_USERNAME)) {
            stmt.setString(1, userName);

            try ( ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractAccountFromResultSet(rs);
                }
            }

        } catch (Exception e) {
            logger.severe("findByUserName ERROR: " + e.getMessage());
        }

        return null;
    }

    private Account extractAccountFromResultSet(ResultSet rs) throws Exception {
        Account account = new Account();
        account.setAccountId(rs.getInt("AccountID"));
        account.setUserName(rs.getString("UserName"));
        account.setPassword(rs.getString("Password"));
        account.setFullName(rs.getString("FullName"));
        account.setEmail(rs.getString("Email"));
        account.setPhone(rs.getString("Phone"));
        account.setAddress(rs.getString("Address"));
        account.setType(rs.getInt("Type"));
        account.setStatus(rs.getBoolean("Status"));
        account.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("CreatedAt")));
        account.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("UpdatedAt")));
        return account;
    }

    @Override
    public boolean existsByEmail(String email) {
        try ( Connection c = DBUtils.getConnection();  PreparedStatement stmt = c.prepareStatement(QueryUtils.EXISTS_BY_EMAIL)) {

            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            return rs.next();

        } catch (Exception e) {
            logger.severe("existsByEmail: " + e.toString());
        }
        return false;
    }

    @Override
    public boolean add(Account account) {
        try ( Connection con = DBUtils.getConnection();  
               PreparedStatement ps = con.prepareStatement(QueryUtils.ADD_ACCOUNT)) {

            ps.setString(1, account.getUserName().trim());
            ps.setString(2, account.getPassword()); 
            ps.setString(3, account.getFullName().trim());
            ps.setString(4, account.getEmail().trim());
            ps.setString(5, account.getPhone().trim());
            ps.setString(6, account.getAddress().trim());
            ps.setInt(7, account.getType());
            ps.setBoolean(8, account.isStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            logger.severe("AccountDAO.add(): " + e.getMessage());
        }

        return false;
    }

}
