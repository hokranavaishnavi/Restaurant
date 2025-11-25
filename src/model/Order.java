package model;

import java.util.List;

public class Order {

        private int id;
        private int customerId;
        private List<OrderItem> items;
        private double totalAmount;
        private String status;

    public Order() {
    }

    public Order(int id, int customerId, List<OrderItem> items, double totalAmount, String status) {
            this.id = id;
            this.customerId = customerId;
            this.items = items;
            this.totalAmount = totalAmount;
            this.status = status;
        }

        // getters & setters

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public int getCustomerId() { return customerId; }
        public void setCustomerId(int customerId) { this.customerId = customerId; }

        public List<OrderItem> getItems() { return items; }
        public void setItems(List<OrderItem> items) { this.items = items; }

        public double getTotalAmount() { return totalAmount; }
        public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        @Override
        public String toString() {
            return "Order{" +
                    "id=" + id +
                    ", customerId=" + customerId +
                    ", items=" + items +
                    ", totalAmount=" + totalAmount +
                    ", status='" + status + '\'' +
                    '}';
        }

}
