package implemented;


import Dao.MenuItemDao;
import config.DBConnection;
import model.MenuItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuItemDaoImpl implements MenuItemDao {

        @Override
        public void add(MenuItem item) throws SQLException {
            String sql = "INSERT INTO menu_items (id, name, price, category) VALUES (?, ?, ?, ?)";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, item.getId());
                ps.setString(2, item.getName());
                ps.setDouble(3, item.getPrice());
                ps.setString(4, item.getCategory());
                ps.executeUpdate();
            }
        }

        @Override
        public MenuItem getById(int id) throws SQLException {
            String sql = "SELECT id, name, price, category FROM menu_items WHERE id = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new MenuItem(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getDouble("price"),
                                rs.getString("category")
                        );
                    }
                }
            }
            return null;
        }

        @Override
        public List<MenuItem> getAll() throws SQLException {
            String sql = "SELECT id, name, price, category FROM menu_items";
            List<MenuItem> items = new ArrayList<>();
            try (Connection conn = DBConnection.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    MenuItem item = new MenuItem(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getString("category")
                    );
                    items.add(item);
                }
            }
            return items;
        }

        @Override
        public void update(MenuItem item) throws SQLException {
            String sql = "UPDATE menu_items SET name = ?, price = ?, category = ? WHERE id = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, item.getName());
                ps.setDouble(2, item.getPrice());
                ps.setString(3, item.getCategory());
                ps.setInt(4, item.getId());
                ps.executeUpdate();
            }
        }

        @Override
        public void delete(int id) throws SQLException {
            String sql = "DELETE FROM menu_items WHERE id = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }

}
