package Dao;

import model.Customer;
import java.sql.SQLException;
import java.util.List;

public interface CustomerDao {
    void add(Customer customer) throws SQLException;
    Customer getById(int id) throws SQLException;
    List<Customer> getAll() throws SQLException;
    void update(Customer customer) throws SQLException;
    void delete(int id) throws SQLException;
}
