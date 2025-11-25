package service;

import Dao.CustomerDao;
import exception.DuplicateEntryException;
import exception.ResourceNotException;
import implemented.CustomerDaoImpl;
import model.Customer;

import java.sql.SQLException;
import java.util.List;

public class CustomerService {

    private static final CustomerDao dao = new CustomerDaoImpl();

    // ✅ Validate phone number (static so can be used in static methods)
    private static void validatePhone(long phone) {
        String phoneStr = Long.toString(phone);
        if (phoneStr.length() != 10) {
            throw new IllegalArgumentException("Phone number must be exactly 10 digits");
        }
        if (!phoneStr.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must contain only digits");
        }
    }

    // ✅ Add customer
    public static void addCustomer(Customer customer) throws Exception {
        if (dao.getById(customer.getId()) != null) {
            throw new DuplicateEntryException("Customer with id " + customer.getId() + " already exists.");
        }

        // Validate phone before inserting
        validatePhone(customer.getPhone());
        dao.add(customer);
    }

    // ✅ Get single customer
    public Customer getCustomer(int id) throws Exception {
        Customer customer = dao.getById(id);
        if (customer == null) {
            throw new ResourceNotException("Customer not found for id " + id);
        }
        return customer;
    }

    // ✅ Get all customers
    public List<Customer> getAllCustomer() throws SQLException {
        return dao.getAll();
    }

    // ✅ Update customer
    public void updateCustomer(Customer cust) throws Exception {
        if (dao.getById(cust.getId()) == null) {
            throw new ResourceNotException("Customer not found for id " + cust.getId());
        }
        validatePhone(cust.getPhone());
        dao.update(cust);
    }

    // ✅ Delete customer
    public void deleteCustomer(int id) throws Exception {
        if (dao.getById(id) == null) {
            throw new ResourceNotException("Customer not found with id " + id);
        }
        dao.delete(id);
    }
}
