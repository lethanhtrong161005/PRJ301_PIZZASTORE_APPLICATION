package pizzastore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import pizzastore.model.Supplier;
import pizzastore.utils.DBUtils;
import pizzastore.utils.QueryUtils;

public class SupplierDAO implements I_SupplierDAO {

    private static final Logger logger = Logger.getLogger(SupplierDAO.class.getName());

    @Override
    public List<Supplier> findAll() {
        List<Supplier> suppliers = new ArrayList<>();
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.FIND_ALL_Supplier)) {

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Supplier s = new Supplier();
                s.setSupplierId(rs.getInt("SupplierID"));
                s.setCompanyName(rs.getString("CompanyName"));
                s.setAddress(rs.getString("Address"));
                s.setPhone(rs.getString("Phone"));
                s.setStatus(rs.getBoolean("Status"));
                suppliers.add(s);
            }

        } catch (Exception e) {
            logger.severe("findAll: " + e.getMessage());
        }
        return suppliers;
    }

    @Override
    public Supplier findById(int id) {
        try ( Connection connection = DBUtils.getConnection();  PreparedStatement statement = connection.prepareStatement(QueryUtils.FIND_BY_ID_Supplier)) {
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                Supplier s = new Supplier();
                s.setSupplierId(rs.getInt("SupplierID"));
                s.setCompanyName(rs.getString("CompanyName"));
                s.setAddress(rs.getString("Address"));
                s.setPhone(rs.getString("Phone"));
                s.setStatus(rs.getBoolean("Status"));
                return s;
            }

        } catch (Exception e) {
            logger.severe("findById: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean add(Supplier supplier) {
        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(QueryUtils.ADD_Supplier)) {

            ps.setString(1, supplier.getCompanyName());
            ps.setString(2, supplier.getAddress());
            ps.setString(3, supplier.getPhone());
            ps.setBoolean(4, supplier.isStatus());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe("add: " + e.toString());
            return false;
        }
    }

    @Override
    public boolean update(Supplier supplier) {
        try ( Connection conn = DBUtils.getConnection();  
              PreparedStatement ps = conn.prepareStatement(QueryUtils.UPDATE_Supplier_BY_ID)) {

            ps.setString(1, supplier.getCompanyName());
            ps.setString(2, supplier.getAddress());
            ps.setString(3, supplier.getPhone());
            ps.setBoolean(4, supplier.isStatus());
            ps.setInt(5, supplier.getSupplierId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.severe("update: " + e.toString());
            return false;
        }
    }

}
