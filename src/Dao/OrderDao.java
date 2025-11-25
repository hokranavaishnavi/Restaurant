package Dao;

import model.Order;
import model.OrderItem;
import java.sql.SQLException;
import java.util.List;

public interface OrderDao {
        void addOrder(Order order) throws SQLException;
        Order getOrderById(int id) throws SQLException;
        List<Order> getAllOrders() throws SQLException;
        void updateOrderItems(int orderId, List<OrderItem> items) throws SQLException;
        void cancelOrder(int orderId) throws SQLException;
}
