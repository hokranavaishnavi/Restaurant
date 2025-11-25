package app;

import model.Customer;
import model.MenuItem;
import model.Order;
import model.OrderItem;
import service.CustomerService;
import service.MenuService;

import service.OrderService;

import java.util.*;



public class RestaurantApp {
    static Scanner sc = new Scanner(System.in);

    static CustomerService customerService = new CustomerService();
    static MenuService menuService = new MenuService();
    static OrderService orderService = new OrderService();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Customer Management");
            System.out.println("2. Menu Management");
            System.out.println("3. Order Management");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> customerMenu();
                    case 2 -> menuMenu();
                    case 3 -> orderMenu();
                    case 4 -> running = false;
                    default -> System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
        System.out.println("Application exited.");
    }

    // ========================== CUSTOMER MENU ==========================
    private static void customerMenu() throws Exception {
        System.out.println("\n=== CUSTOMER MANAGEMENT ===");
        System.out.println("1. Add");
        System.out.println("2. View");
        System.out.println("3. Update");
        System.out.println("4. Delete");
        System.out.println("5. Back");
        System.out.print("Choice: ");
        int c = sc.nextInt();
        sc.nextLine();

        switch (c) {
            case 1 -> {
                System.out.print("ID: ");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Phone: ");
                long phone = sc.nextLong();
                customerService.addCustomer(new Customer(id, name, phone));
                System.out.println("Customer added!");
            }
            case 2 -> {
                List<Customer> list = customerService.getAllCustomer();
                list.forEach(System.out::println);
            }
            case 3 -> {
                System.out.print("ID to update: ");
                int id = sc.nextInt(); sc.nextLine();
                Customer cst = customerService.getCustomer(id);
                if (cst == null) {
                    System.out.println("Not found!");
                    return;
                }
                System.out.print("New name: ");
                cst.setName(sc.nextLine());
                System.out.print("New phone: ");
                cst.setPhone(sc.nextLong());
                customerService.updateCustomer(cst);
                System.out.println("Updated!");
            }
            case 4 -> {
                System.out.print("ID to delete: ");
                int id = sc.nextInt();
                customerService.deleteCustomer(id);
                System.out.println("Deleted!");
            }
            case 5 -> { return; }
            default -> System.out.println("Invalid option!");
        }
    }

    // ========================== MENU MANAGEMENT ==========================
    private static void menuMenu() throws Exception {
        System.out.println("\n=== MENU MANAGEMENT ===");
        System.out.println("1. Add Item");
        System.out.println("2. View Items");
        System.out.println("3. Update Item");
        System.out.println("4. Delete Item");
        System.out.println("5. Back");
        System.out.print("Choice: ");
        int c = sc.nextInt();
        sc.nextLine();

        switch (c) {
            case 1 -> {
                System.out.print("ID: ");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                sc.nextLine();
                System.out.print("Category: ");
                String cat = sc.nextLine();
                menuService.addMenuItem(new MenuItem(id, name, price, cat));
                System.out.println("Item added!");
            }
            case 2 -> {
                List<MenuItem> list = menuService.getAllMenuItems();
                list.forEach(System.out::println);
            }
            case 3 -> {
                System.out.print("ID to update: ");
                int id = sc.nextInt(); sc.nextLine();
                MenuItem item = menuService.getMenuItem(id);
                if (item == null) {
                    System.out.println("Not found!");
                    return;
                }
                System.out.print("New name: ");
                item.setName(sc.nextLine());
                System.out.print("New price: ");
                item.setPrice(sc.nextDouble());
                sc.nextLine();
                System.out.print("New category: ");
                item.setCategory(sc.nextLine());
                menuService.updateMenuItem(item);
                System.out.println("Updated!");
            }
            case 4 -> {
                System.out.print("ID to delete: ");
                int id = sc.nextInt();
                menuService.deleteMenuItem(id);
                System.out.println("Deleted!");
            }
            case 5 -> { return; }
            default -> System.out.println("Invalid option!");
        }
    }

    // ========================== ORDER MANAGEMENT ==========================
    private static void orderMenu() throws Exception {
        System.out.println("\n=== ORDER MANAGEMENT ===");
        System.out.println("1. Create Order");
        System.out.println("2. View Orders");
        System.out.println("3. Cancel Order");
        System.out.println("4. Back");
        System.out.print("Choice: ");
        int c = sc.nextInt();
        sc.nextLine();

        switch (c) {
            case 1 -> {
                System.out.print("Order ID: ");
                int orderId = sc.nextInt();
                System.out.print("Customer ID: ");
                int customerId = sc.nextInt();
                List<OrderItem> items = new ArrayList<>();
                boolean addMore = true;
                while (addMore) {
                    System.out.print("Menu Item ID: ");
                    int menuId = sc.nextInt();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    items.add(new OrderItem(0, orderId, menuId, qty));
                    System.out.print("Add more items? (y/n): ");
                    addMore = sc.next().equalsIgnoreCase("y");
                }
                sc.nextLine();
                Order order = new Order(orderId, customerId, items, 5.0, "Pending");

                orderService.createOrder(order);
                System.out.println("Order created!");
            }
            case 2 -> {
                List<Order> orders = orderService.getAllOrders();
                orders.forEach(System.out::println);
            }
            case 3 -> {
                System.out.print("Order ID to cancel: ");
                int id = sc.nextInt();
                orderService.cancelOrder(id);
                System.out.println("Order cancelled!");
            }
            case 4 -> { return; }
            default -> System.out.println("Invalid option!");
        }
    }
}
