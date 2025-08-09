package pizzastore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import pizzastore.model.Account;
import pizzastore.model.Order;
import pizzastore.utils.DBUtils;
import pizzastore.utils.DateTimeUtils;
import static pizzastore.utils.DateTimeUtils.toLocalDateTime;
import pizzastore.utils.QueryUtils;

public class OrderDAO implements I_OrderDAO {

    private static final Logger logger = Logger.getLogger(OrderDAO.class.getName());

    @Override
    public int addOrderAndReturnId(Order order, Connection conn) {
        try ( PreparedStatement ps = conn.prepareStatement(QueryUtils.ADD_ORDER)) {
            ps.setInt(1, order.getAccount().getAccountId());
            ps.setTimestamp(2, Timestamp.valueOf(order.getOrderDate()));
            ps.setTimestamp(3, Timestamp.valueOf(order.getRequiredDate()));
            ps.setTimestamp(4, null);
            ps.setDouble(5, order.getFreight());
            ps.setString(6, order.getShipAddress());
            ps.setString(7, order.getStatus().toString());
            ps.setTimestamp(8, Timestamp.valueOf(order.getCreatedAt()));
            ps.setTimestamp(9, Timestamp.valueOf(order.getUpdatedAt()));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            logger.severe("addOrderAndReturnId: " + e.getMessage());
        }

        return -1;
    }

    @Override
    public List<Order> findAll() {
        List<Order> orders = new ArrayList<>();
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement ps = connection.prepareStatement(QueryUtils.FIND_ALL_ORDER)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Account account = new Account();
                account.setAccountId(rs.getInt("AccountID"));
                account.setUserName(rs.getString("UserName"));
                account.setFullName(rs.getString("FullName"));
                account.setEmail(rs.getString("Email"));
                account.setPhone(rs.getString("Phone"));
                account.setAddress(rs.getString("Address"));
                account.setType(rs.getInt("Type"));
                account.setStatus(rs.getBoolean("AccountStatus"));
                account.setCreatedAt(rs.getTimestamp("AccountCreated").toLocalDateTime());
                account.setUpdatedAt(rs.getTimestamp("AccountUpdated").toLocalDateTime());

                Order order = new Order();
                order.setOrderId(rs.getInt("OrderID"));
                order.setAccount(account);
                order.setOrderDate(rs.getTimestamp("OrderDate").toLocalDateTime());
                order.setRequiredDate(rs.getTimestamp("RequiredDate").toLocalDateTime());

                Timestamp shippedTs = rs.getTimestamp("ShippedDate");
                if (shippedTs != null) {
                    order.setShippedDate(shippedTs.toLocalDateTime());
                }

                order.setFreight(rs.getDouble("Freight"));
                order.setShipAddress(rs.getString("ShipAddress"));
                order.setStatus(rs.getString("OrderStatus"));
                order.setCreatedAt(rs.getTimestamp("OrderCreated").toLocalDateTime());
                order.setUpdatedAt(rs.getTimestamp("OrderUpdated").toLocalDateTime());

                orders.add(order);
            }

        } catch (Exception e) {
            logger.severe("findAll: " + e.getMessage());
        }
        return orders;
    }

    @Override
    public boolean updateOrder(Order o) {
        int rowUpdated = 0;
        try ( Connection c = DBUtils.getConnection();  PreparedStatement ps = c.prepareStatement(QueryUtils.UPDATE_ORDER_BY_ID)) {

            ps.setString(1, o.getStatus().name());

            if (o.getShippedDate() != null) {
                ps.setTimestamp(2, Timestamp.valueOf(o.getShippedDate()));
            } else {
                ps.setNull(2, java.sql.Types.TIMESTAMP);
            }

            ps.setDouble(3, o.getFreight());

            ps.setString(4, o.getShipAddress());

            ps.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));

            ps.setInt(6, o.getOrderId());

            rowUpdated = ps.executeUpdate();

        } catch (Exception e) {
            logger.severe("updateOrder: " + e.getMessage());
        }
        return rowUpdated > 0;
    }

    @Override
    public Order findById(int id) {
        try ( Connection c = DBUtils.getConnection();  PreparedStatement ps = c.prepareStatement(QueryUtils.FIND_ORDER_BY_ID)) {

            ps.setInt(1, id);

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    Account acc = new Account();
                    acc.setAccountId(rs.getInt("AccountID"));
                    acc.setUserName(rs.getString("UserName"));
                    acc.setPassword(rs.getString("Password"));
                    acc.setFullName(rs.getString("FullName"));
                    acc.setEmail(rs.getString("Email"));
                    acc.setPhone(rs.getString("Phone"));
                    acc.setAddress(rs.getString("Address"));
                    acc.setType(rs.getInt("Type"));
                    acc.setStatus(rs.getBoolean("AccountStatus"));
                    acc.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccCreatedAt")));
                    acc.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccUpdatedAt")));

                    Order o = new Order();
                    o.setOrderId(rs.getInt("OrderID"));
                    o.setAccount(acc);
                    o.setOrderDate(toLocalDateTime(rs.getTimestamp("OrderDate")));
                    o.setRequiredDate(toLocalDateTime(rs.getTimestamp("RequiredDate")));
                    o.setShippedDate(toLocalDateTime(rs.getTimestamp("ShippedDate")));
                    o.setFreight(rs.getDouble("Freight"));
                    o.setShipAddress(rs.getString("ShipAddress"));
                    o.setStatus(rs.getString("Status"));
                    o.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("CreatedAt")));
                    o.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("UpdatedAt")));

                    return o;
                }
            }
        } catch (Exception e) {
            logger.severe("findById: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<Order> findOrderByAccountId(int id) {
        List<Order> orders = new ArrayList<>();

        try ( Connection c = DBUtils.getConnection();  PreparedStatement ps = c.prepareStatement(QueryUtils.FIND_ORDERS_BY_ACCOUNT_ID)) {

            ps.setInt(1, id);

            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Account acc = new Account();
                    acc.setAccountId(rs.getInt("AccountID"));
                    acc.setUserName(rs.getString("UserName"));
                    acc.setFullName(rs.getString("FullName"));
                    acc.setEmail(rs.getString("Email"));
                    acc.setPhone(rs.getString("Phone"));
                    acc.setAddress(rs.getString("Address"));
                    acc.setType(rs.getInt("Type"));
                    acc.setStatus(rs.getBoolean("AccountStatus"));
                    acc.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccountCreated")));
                    acc.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccountUpdated")));

                    Order o = new Order();
                    o.setOrderId(rs.getInt("OrderID"));
                    o.setAccount(acc);
                    o.setOrderDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderDate")));
                    o.setRequiredDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("RequiredDate")));
                    o.setShippedDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ShippedDate")));
                    o.setFreight(rs.getDouble("Freight"));
                    o.setShipAddress(rs.getString("ShipAddress"));
                    o.setStatus(rs.getString("OrderStatus"));
                    o.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderCreated")));
                    o.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderUpdated")));

                    orders.add(o);
                }
            }

        } catch (Exception e) {
            logger.severe("findOrderByAccountId: " + e.getMessage());
        }

        return orders;
    }

}
