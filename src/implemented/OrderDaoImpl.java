package implemented;


import Dao.OrderDao;
import config.DBConnection;
import model.Order;
import model.OrderItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

        @Override
        public void addOrder(Order order) throws SQLException {
            String insertOrderSql = "INSERT INTO orders (id, customer_id, total_amount, status) VALUES (?, ?, ?, ?)";
            String insertItemSql = "INSERT INTO order_items (order_id, menu_item_id, quantity) VALUES (?, ?, ?)";

            try (Connection conn = DBConnection.getConnection()) {
                // Use transaction
                conn.setAutoCommit(false);

                try (PreparedStatement psOrder = conn.prepareStatement(insertOrderSql);
                     PreparedStatement psItem = conn.prepareStatement(insertItemSql)) {

                    psOrder.setInt(1, order.getId());
                    psOrder.setInt(2, order.getCustomerId());
                    psOrder.setDouble(3, order.getTotalAmount());
                    psOrder.setString(4, order.getStatus());
                    psOrder.executeUpdate();

                    for (OrderItem item : order.getItems()) {
                        psItem.setInt(1, order.getId());
                        psItem.setInt(2, item.getMenuItemId());
                        psItem.setInt(3, item.getQuantity());
                        psItem.executeUpdate();
                    }

                    conn.commit();
                } catch (SQLException e) {
                    conn.rollback();
                    throw e;
                } finally {
                    conn.setAutoCommit(true);
                }
            }
        }

        @Override
        public Order getOrderById(int id) throws SQLException {
            String selectOrderSql = "SELECT id, customer_id, total_amount, status FROM orders WHERE id = ?";
            String selectItemsSql = "SELECT id, menu_item_id, quantity FROM order_items WHERE order_id = ?";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement psOrder = conn.prepareStatement(selectOrderSql);
                 PreparedStatement psItems = conn.prepareStatement(selectItemsSql)) {

                psOrder.setInt(1, id);
                try (ResultSet rsOrder = psOrder.executeQuery()) {
                    if (!rsOrder.next()) {
                        return null;
                    }
                    Order order = new Order();
                    order.setId(rsOrder.getInt("id"));
                    order.setCustomerId(rsOrder.getInt("customer_id"));
                    order.setTotalAmount(rsOrder.getDouble("total_amount"));
                    order.setStatus(rsOrder.getString("status"));

                    psItems.setInt(1, id);
                    try (ResultSet rsItems = psItems.executeQuery()) {
                        List<OrderItem> items = new ArrayList<>();
                        while (rsItems.next()) {
                            OrderItem item = new OrderItem(
                                    rsItems.getInt("id"),
                                    id,
                                    rsItems.getInt("menu_item_id"),
                                    rsItems.getInt("quantity")
                            );
                            items.add(item);
                        }
                        order.setItems(items);
                    }

                    return order;
                }
            }
        }

        @Override
        public List<Order> getAllOrders() throws SQLException {
            String sql = "SELECT id FROM orders";
            List<Order> result = new ArrayList<>();
            try (Connection conn = DBConnection.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                OrderDaoImpl dao = new OrderDaoImpl(); // careful: re-use or refactor
                while (rs.next()) {
                    int id = rs.getInt("id");
                    Order order = dao.getOrderById(id);
                    if (order != null) {
                        result.add(order);
                    }
                }
            }
            return result;
        }

        @Override
        public void updateOrderItems(int orderId, List<OrderItem> items) throws SQLException {
            String deleteSql = "DELETE FROM order_items WHERE order_id = ?";
            String insertSql = "INSERT INTO order_items (order_id, menu_item_id, quantity) VALUES (?, ?, ?)";

            try (Connection conn = DBConnection.getConnection()) {
                conn.setAutoCommit(false);
                try (PreparedStatement psDel = conn.prepareStatement(deleteSql);
                     PreparedStatement psIns = conn.prepareStatement(insertSql)) {

                    psDel.setInt(1, orderId);
                    psDel.executeUpdate();

                    for (OrderItem item : items) {
                        psIns.setInt(1, orderId);
                        psIns.setInt(2, item.getMenuItemId());
                        psIns.setInt(3, item.getQuantity());
                        psIns.executeUpdate();
                    }

                    conn.commit();
                } catch (SQLException e) {
                    conn.rollback();
                    throw e;
                } finally {
                    conn.setAutoCommit(true);
                }
            }
        }

        @Override
        public void cancelOrder(int orderId) throws SQLException {
            String sql = "UPDATE orders SET status = ? WHERE id = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "Cancelled");
                ps.setInt(2, orderId);
                ps.executeUpdate();
            }
        }
    }


