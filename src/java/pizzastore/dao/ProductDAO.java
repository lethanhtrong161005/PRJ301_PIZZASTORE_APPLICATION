package pizzastore.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;
import pizzastore.model.Category;
import pizzastore.model.Product;
import pizzastore.model.ProductSalesReport;
import pizzastore.model.Supplier;
import pizzastore.utils.DBUtils;
import pizzastore.utils.DateTimeUtils;
import pizzastore.utils.QueryUtils;

public class ProductDAO implements I_ProductDAO {

    private static final Logger logger = Logger.getLogger(ProductDAO.class.getName());
    private OrderDetailDAO orderDetailDAO = new OrderDetailDAO();

    @Override
    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();

        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.FIND_ALL_PRODUCTS_WITH_FULL_INFO)) {
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                products.add(extractProductFromResultSet(rs));
            }

        } catch (Exception e) {
            logger.severe("findAll: " + e.getMessage());
            e.printStackTrace();
        }

        return products;
    }

    private Product extractProductFromResultSet(ResultSet rs) throws Exception {
        Category category = new Category(
                rs.getInt("CategoryID"),
                rs.getString("CategoryName"),
                rs.getString("CategoryDescription"),
                rs.getBoolean("CategoryStatus")
        );

        Supplier supplier = new Supplier(
                rs.getInt("SupplierID"),
                rs.getString("CompanyName"),
                rs.getString("SupplierAddress"),
                rs.getString("SupplierPhone"),
                rs.getBoolean("SupplierStatus")
        );

        Product product = new Product();
        product.setProductId(rs.getInt("ProductID"));
        product.setProductName(rs.getString("ProductName"));
        product.setQuantityPerUnit(rs.getString("QuantityPerUnit"));
        product.setUnitPrice(rs.getDouble("UnitPrice"));
        product.setProductImage(rs.getString("ProductImage"));
        product.setDescription(rs.getString("Description"));
        product.setIsPizzaOfTheWeek(rs.getBoolean("IsPizzaOfTheWeek"));
        product.setStatus(rs.getBoolean("ProductStatus"));
        product.setCreatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ProductCreatedAt")));
        product.setUpdatedAt(DateTimeUtils.toLocalDateTime(rs.getTimestamp("ProductUpdatedAt")));
        product.setCategory(category);
        product.setSupplier(supplier);

        return product;
    }

    @Override
    public Product findById(int id) {
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.FIND_PRODUCT_BY_ID)) {
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return extractProductFromResultSet(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
            logger.severe("findById: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean deleteById(int id) {
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.DELETE_PRODUCT_BY_ID)) {

            statement.setInt(1, id);
            int rowDeleted = statement.executeUpdate();
            return rowDeleted > 0;

        } catch (Exception e) {
            e.printStackTrace();
            logger.severe("deleteById: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean add(Product product) {
        int rowAdded = 0;
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.ADD_PRODUCT)) {

            statement.setString(1, product.getProductName());
            statement.setInt(2, product.getSupplier().getSupplierId());
            statement.setInt(3, product.getCategory().getCategoryId());
            statement.setString(4, product.getQuantityPerUnit());
            statement.setDouble(5, product.getUnitPrice());
            statement.setString(6, product.getProductImage());
            statement.setString(7, product.getDescription());
            statement.setBoolean(8, product.isIsPizzaOfTheWeek());
            statement.setBoolean(9, product.isStatus());
            statement.setTimestamp(10, DateTimeUtils.toTimestamp(product.getCreatedAt()));
            statement.setTimestamp(11, DateTimeUtils.toTimestamp(product.getUpdatedAt()));

            rowAdded = statement.executeUpdate();

        } catch (Exception e) {
            logger.severe("add: " + e.getMessage());
        }

        return rowAdded > 0;
    }

    @Override
    public boolean update(Product product) {
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.UPDATE_PRODUCT)) {
            statement.setString(1, product.getProductName());
            statement.setInt(2, product.getSupplier().getSupplierId());
            statement.setInt(3, product.getCategory().getCategoryId());
            statement.setString(4, product.getQuantityPerUnit());
            statement.setDouble(5, product.getUnitPrice());
            statement.setString(6, product.getProductImage());
            statement.setString(7, product.getDescription());
            statement.setBoolean(8, product.isIsPizzaOfTheWeek());
            statement.setBoolean(9, product.isStatus());
            statement.setTimestamp(10, DateTimeUtils.toTimestamp(product.getUpdatedAt()));
            statement.setInt(11, product.getProductId());

            return statement.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe("update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Product> searchProducts(String name, Float minPrice, Float maxPrice) {
        List<Product> list = new ArrayList<>();

        StringBuilder query = new StringBuilder(
                "SELECT "
                + "p.ProductID, p.ProductName, p.QuantityPerUnit, p.UnitPrice, "
                + "p.ProductImage, p.Description, p.IsPizzaOfTheWeek, "
                + "p.Status AS ProductStatus, p.CreatedAt AS ProductCreatedAt, p.UpdatedAt AS ProductUpdatedAt, "
                + "c.CategoryID, c.CategoryName, c.Description AS CategoryDescription, c.Status AS CategoryStatus, "
                + "s.SupplierID, s.CompanyName, s.Address AS SupplierAddress, s.Phone AS SupplierPhone, s.Status AS SupplierStatus "
                + "FROM Products p "
                + "JOIN Categories c ON p.CategoryID = c.CategoryID "
                + "JOIN Suppliers s ON p.SupplierID = s.SupplierID "
                + "WHERE p.Status = 1"
        );
        boolean isNameEmpty = (name == null || name.trim().isEmpty());
        if (!isNameEmpty) {
            query.append(" AND ProductName LIKE ?");
        }

        if (minPrice != null) {
            query.append(" AND UnitPrice >= ?");
        }

        if (maxPrice != null) {
            query.append(" AND UnitPrice <= ?");
        }

        try ( Connection connection = DBUtils.getConnection();  PreparedStatement stmt = connection.prepareStatement(query.toString())) {
            int index = 1;
            if (!isNameEmpty) {
                stmt.setString(index++, "%" + name.trim() + "%");
            }
            if (minPrice != null) {
                stmt.setDouble(index++, minPrice);
            }
            if (maxPrice != null) {
                stmt.setDouble(index++, maxPrice);
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(extractProductFromResultSet(rs));
            }
        } catch (Exception e) {
            logger.severe("searchProducts: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<ProductSalesReport> getSalesByProduct(Date startDate, Date endDate) {
        List<ProductSalesReport> reports = new ArrayList<>();
        String sql = "{CALL sp_SalesByProduct(?, ?)}";

        try (   Connection connection = DBUtils.getConnection();
                CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setDate(1, new java.sql.Date(startDate.getTime()));
            stmt.setDate(2, new java.sql.Date(endDate.getTime()));

            try ( ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ProductSalesReport report = new ProductSalesReport();
                    report.setProductId(rs.getInt("ProductID"));
                    report.setProductName(rs.getString("ProductName"));
                    report.setTotalQuantity(rs.getInt("TotalQuantity"));
                    report.setTotalRevenue(rs.getDouble("TotalRevenue"));
                    reports.add(report);
                }
            }
        } catch (Exception e) {
            logger.severe("getSalesByProduct: " + e.toString());
        }

        return reports;
    }

    @Override
    public List<Product> findByCategoryId(int id) {
         List<Product> products = new ArrayList<>();

        try ( Connection connection = DBUtils.getConnection();  
                PreparedStatement statement = connection.prepareStatement(QueryUtils.FIND_PRODUCTS_BY_CATEGORY_ID)) {
            
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                products.add(extractProductFromResultSet(rs));
            }

        } catch (Exception e) {
            logger.severe("findByCategoryId: " + e.getMessage());
        }

        return products;
    }


}
