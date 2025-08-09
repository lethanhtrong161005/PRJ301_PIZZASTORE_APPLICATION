package pizzastore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import pizzastore.model.Account;
import pizzastore.model.CartItem;
import pizzastore.model.Category;
import pizzastore.model.Order;
import pizzastore.model.OrderDetail;
import pizzastore.model.Product;
import pizzastore.model.Supplier;
import pizzastore.utils.DBUtils;
import pizzastore.utils.DateTimeUtils;
import pizzastore.utils.QueryUtils;

public class OrderDetailDAO implements I_OrderDetailDAO {

    private static final Logger logger = Logger.getLogger(OrderDetailDAO.class.getName());

    @Override
    public boolean existsOrderDetailByProductId(int productId) {
        int count = 0;
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.COUNT_ORDER_DETAILS_BY_PRODUCT_ID)) {

            statement.setInt(1, productId);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
            logger.severe("existsOrderDetailByProductId: " + e.getMessage());
        }
        return count > 0;
    }

    @Override
    public boolean addOrderDetails(int orderId, List<CartItem> items, Connection conn) {
        try ( PreparedStatement ps = conn.prepareStatement(QueryUtils.ADD_ORDER_DETAILS)) {
            for (CartItem item : items) {
                ps.setInt(1, orderId);
                ps.setInt(2, item.getProduct().getProductId());
                ps.setDouble(3, item.getProduct().getUnitPrice());
                ps.setInt(4, item.getQuantity());
                ps.addBatch();
            }
            ps.executeBatch();
            return true;
        } catch (SQLException e) {
            logger.severe("addOrderDetails: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<OrderDetail> getOrderDetailsByOrderId(int orderId) {
        List<OrderDetail> list = new ArrayList<>();

        try ( Connection con = DBUtils.getConnection();  PreparedStatement ps = con.prepareStatement(QueryUtils.FIND_ORDER_DETAILS_BY_ORDER_ID)) {

            ps.setInt(1, orderId);
            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                   
                    Category category = new Category();
                    category.setCategoryId(rs.getInt("CategoryID"));
                    category.setCategoryName(rs.getString("CategoryName"));
                    category.setDescription(rs.getString("CategoryDesc"));
                    category.setStatus(rs.getBoolean("CategoryStatus"));

                  
                    Supplier supplier = new Supplier();
                    supplier.setSupplierId(rs.getInt("SupplierID"));
                    supplier.setCompanyName(rs.getString("CompanyName"));
                    supplier.setAddress(rs.getString("SupplierAddress"));
                    supplier.setPhone(rs.getString("Phone"));
                    supplier.setStatus(rs.getBoolean("SupplierStatus"));

                
                    Product product = new Product();
                    product.setProductId(rs.getInt("ProductID"));
                    product.setProductName(rs.getString("ProductName"));
                    product.setQuantityPerUnit(rs.getString("QuantityPerUnit"));
                    product.setUnitPrice(rs.getFloat("ProductPrice"));
                    product.setProductImage(rs.getString("ProductImage"));
                    product.setDescription(rs.getString("Description"));
                    product.setIsPizzaOfTheWeek(rs.getBoolean("IsPizzaOfTheWeek"));
                    product.setStatus(rs.getBoolean("ProductStatus"));
                    product.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ProductCreatedAt")));
                    product.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ProductUpdatedAt")));
                    product.setCategory(category);
                    product.setSupplier(supplier);

                  
                    Account account = new Account();
                    account.setAccountId(rs.getInt("AccountID"));
                    account.setUserName(rs.getString("UserName"));
                    account.setPassword(rs.getString("Password"));
                    account.setFullName(rs.getString("FullName"));
                    account.setEmail(rs.getString("Email"));
                    account.setPhone(rs.getString("AccountPhone"));
                    account.setAddress(rs.getString("AccountAddress"));
                    account.setType(rs.getInt("Type"));
                    account.setStatus(rs.getBoolean("AccountStatus"));
                    account.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccountCreatedAt")));
                    account.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccountUpdatedAt")));

                    Order order = new Order();
                    order.setOrderId(rs.getInt("OrderID"));
                    order.setOrderDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderDate")));
                    order.setRequiredDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("RequiredDate")));
                    order.setShippedDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ShippedDate")));
                    order.setFreight(rs.getDouble("Freight"));
                    order.setShipAddress(rs.getString("ShipAddress"));
                    order.setStatus(rs.getString("OrderStatus"));
                    order.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderCreatedAt")));
                    order.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderUpdatedAt")));
                    order.setAccount(account);

                  
                    OrderDetail od = new OrderDetail();
                    od.setOrder(order);
                    od.setProduct(product);
                    od.setUnitPrice(rs.getDouble("OrderUnitPrice"));
                    od.setQuantity(rs.getInt("Quantity"));

                    list.add(od);
                }
            }
        } catch (Exception e) {
            logger.severe("getOrderDetailsByOrderId: " + e.getMessage());
        }

        return list;
    }

    @Override
    public List<OrderDetail> findByOrderIdOrStatusOrder(Integer orderID, String status) {
        List<OrderDetail> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(QueryUtils.SEARCH_ORDER_WITH_DETAILS_BASE);
        List<Object> params = new ArrayList<>();

        if (orderID != null) {
            sql.append(" AND od.OrderID = ? ");
            params.add(orderID);
        }

        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND o.Status = ? ");
            params.add(status.trim().toUpperCase());
        }

        try ( Connection c = DBUtils.getConnection();  
              PreparedStatement ps = c.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                  
                    Category category = new Category();
                    category.setCategoryId(rs.getInt("CategoryID"));
                    category.setCategoryName(rs.getString("CategoryName"));
                    category.setDescription(rs.getString("CategoryDesc"));
                    category.setStatus(rs.getBoolean("CategoryStatus"));

                    Supplier supplier = new Supplier();
                    supplier.setSupplierId(rs.getInt("SupplierID"));
                    supplier.setCompanyName(rs.getString("CompanyName"));
                    supplier.setAddress(rs.getString("SupplierAddress"));
                    supplier.setPhone(rs.getString("Phone"));
                    supplier.setStatus(rs.getBoolean("SupplierStatus"));

                    Product product = new Product();
                    product.setProductId(rs.getInt("ProductID"));
                    product.setProductName(rs.getString("ProductName"));
                    product.setQuantityPerUnit(rs.getString("QuantityPerUnit"));
                    product.setUnitPrice(rs.getFloat("ProductPrice"));
                    product.setProductImage(rs.getString("ProductImage"));
                    product.setDescription(rs.getString("Description"));
                    product.setIsPizzaOfTheWeek(rs.getBoolean("IsPizzaOfTheWeek"));
                    product.setStatus(rs.getBoolean("ProductStatus"));
                    product.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ProductCreatedAt")));
                    product.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ProductUpdatedAt")));
                    product.setCategory(category);
                    product.setSupplier(supplier);

                    Account account = new Account();
                    account.setAccountId(rs.getInt("AccountID"));
                    account.setUserName(rs.getString("UserName"));
                    account.setPassword(rs.getString("Password"));
                    account.setFullName(rs.getString("FullName"));
                    account.setEmail(rs.getString("Email"));
                    account.setPhone(rs.getString("AccountPhone"));
                    account.setAddress(rs.getString("AccountAddress"));
                    account.setType(rs.getInt("Type"));
                    account.setStatus(rs.getBoolean("AccountStatus"));
                    account.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccountCreatedAt")));
                    account.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("AccountUpdatedAt")));

                    Order order = new Order();
                    order.setOrderId(rs.getInt("OrderID"));
                    order.setOrderDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderDate")));
                    order.setRequiredDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("RequiredDate")));
                    order.setShippedDate(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ShippedDate")));
                    order.setFreight(rs.getDouble("Freight"));
                    order.setShipAddress(rs.getString("ShipAddress"));
                    order.setStatus(rs.getString("OrderStatus"));
                    order.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderCreatedAt")));
                    order.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("OrderUpdatedAt")));
                    order.setAccount(account);

                    // OrderDetail
                    OrderDetail od = new OrderDetail();
                    od.setOrder(order);
                    od.setProduct(product);
                    od.setUnitPrice(rs.getDouble("OrderUnitPrice"));
                    od.setQuantity(rs.getInt("Quantity"));

                    list.add(od);
                }
            }

        } catch (Exception e) {
            logger.severe("findByOrderIdOrStatusOrder: " + e.toString());
        }

        return list;
    }

}
