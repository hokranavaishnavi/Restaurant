package implemented;

import Dao.CustomerDao;
import config.DBConnection;
import model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDaoImpl implements CustomerDao {

    @Override
    public void add(Customer customer) throws SQLException {
        String sql = "INSERT INTO customeritem (id, name, phone) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customer.getId());
            ps.setString(2, customer.getName());
            ps.setLong(3, customer.getPhone());
            ps.executeUpdate();
        }
    }

    @Override
    public Customer getById(int id) throws SQLException {
        String sql = "SELECT id, name, phone FROM customeritem WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getLong("phone")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public List<Customer> getAll() throws SQLException {
        String sql = "SELECT id, name, phone FROM customeritem";
        List<Customer> customers = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                customers.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getLong("phone")
                ));
            }
        }
        return customers;
    }

    @Override
    public void update(Customer customer) throws SQLException {
        String sql = "UPDATE customeritem SET name = ?, phone = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, customer.getName());
            ps.setLong(2, customer.getPhone());
            ps.setInt(3, customer.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM customeritem WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
