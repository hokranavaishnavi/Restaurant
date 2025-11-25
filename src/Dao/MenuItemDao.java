package Dao;

import model.MenuItem;
import java.sql.SQLException;
import java.util.List;

public interface MenuItemDao {
        void add(MenuItem item) throws SQLException;
        MenuItem getById(int id) throws SQLException;
        List<MenuItem> getAll() throws SQLException;
        void update(MenuItem item) throws SQLException;
        void delete(int id) throws SQLException;
}
