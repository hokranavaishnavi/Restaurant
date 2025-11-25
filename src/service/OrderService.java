package service;

import Dao.OrderDao;
import exception.ResourceNotException;
import implemented.OrderDaoImpl;
import model.Order;
import model.OrderItem;

import java.util.List;

public class OrderService {

        private final OrderDao dao = new OrderDaoImpl();

        public void createOrder(Order order) throws Exception {
            // optionally validate customer, items, etc.
            dao.addOrder(order);
        }

        public Order getOrder(int id) throws Exception {
            Order o = dao.getOrderById(id);
            if (o == null) {
                throw new ResourceNotException("Order not found with id " + id);
            }
            return o;
        }

        public List<Order> getAllOrders() throws Exception {
            return dao.getAllOrders();
        }

        public void updateOrder(int orderId, List<OrderItem> items) throws Exception {
            Order existing = dao.getOrderById(orderId);
            if (existing == null) {
                throw new ResourceNotException("Order not found with id " + orderId);
            }
            dao.updateOrderItems(orderId, items);
        }

        public void cancelOrder(int orderId) throws Exception {
            Order existing = dao.getOrderById(orderId);
            if (existing == null) {
                throw new ResourceNotException("Order not found with id " + orderId);
            }
            dao.cancelOrder(orderId);

    }

}
