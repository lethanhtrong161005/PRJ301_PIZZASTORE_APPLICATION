package pizzastore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import pizzastore.model.Category;
import pizzastore.utils.DBUtils;
import pizzastore.utils.QueryUtils;

public class CategoriesDAO implements I_CategoriesDAO {

    private static final Logger logger = Logger.getLogger(CategoriesDAO.class.getName());

    @Override
    public List<Category> findAll() {
        List<Category> categories = new ArrayList<>();
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.FIND_ALL_CATEGORY)) {

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Category category = new Category();
                category.setCategoryId(rs.getInt("CategoryID"));
                category.setCategoryName(rs.getString("CategoryName"));
                category.setDescription(rs.getString("Description"));
                category.setStatus(rs.getBoolean("Status"));
                categories.add(category);
            }
        } catch (Exception e) {
            logger.severe("findAll: " + e.getMessage());
        }
        return categories;
    }

    @Override
    public Category findById(int id) {
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.FIND_BY_ID_CATEGORY)) {

            statement.setInt(1, id);

            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                Category category = new Category();
                category.setCategoryId(rs.getInt("CategoryID"));
                category.setCategoryName(rs.getString("CategoryName"));
                category.setDescription(rs.getString("Description"));
                category.setStatus(rs.getBoolean("Status"));
                return category;
            }

        } catch (Exception e) {
            logger.severe("findById: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean add(Category c) {
        int rowAdded = 0;
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.ADD_CATEGORY)) {

            statement.setString(1, c.getCategoryName());
            statement.setString(2, c.getDescription());
            statement.setBoolean(3, c.isStatus());

            rowAdded = statement.executeUpdate();

        } catch (Exception e) {
            logger.severe("add: " + e.getMessage());
        }
        return rowAdded > 0;
    }

    @Override
    public boolean update(Category c) {
        int rows = 0;
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.UPDATE_CATEGORY_BY_ID)) {

            statement.setString(1, c.getCategoryName());
            statement.setString(2, c.getDescription());
            statement.setBoolean(3, c.isStatus());
            statement.setInt(4, c.getCategoryId());

            rows = statement.executeUpdate();
        } catch (Exception e) {
            logger.severe("update: " + e.getMessage());
        }
        return rows > 0;
    }

    @Override
    public boolean delete(int categoryId) {
        try (
            Connection conn = DBUtils.getConnection();  
            PreparedStatement stmt = conn.prepareStatement(QueryUtils.DELETE_CATEGORY_BY_ID)) {

            stmt.setInt(1, categoryId);

            int row = stmt.executeUpdate();
            return row > 0;

        } catch (Exception e) {
            logger.severe("delete: " + e.getMessage());
            return false;
        }
    }

}
