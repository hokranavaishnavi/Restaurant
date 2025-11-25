package service;


import Dao.MenuItemDao;
import exception.DuplicateEntryException;
import exception.ResourceNotException;
import implemented.MenuItemDaoImpl;
import model.MenuItem;

import java.sql.SQLException;
import java.util.List;

public class MenuService {
        private final MenuItemDao dao = new MenuItemDaoImpl();

        public void addMenuItem(MenuItem item) throws Exception {
            if (dao.getById(item.getId()) != null) {
                throw new DuplicateEntryException("Menu item with id " + item.getId() + " already exists");
            }
            dao.add(item);
        }

        public MenuItem getMenuItem(int id) throws Exception {
            MenuItem item = dao.getById(id);
            if (item == null) {
                throw new ResourceNotException("Menu item not found for id " + id);
            }
            return item;
        }

        public List<MenuItem> getAllMenuItems() throws SQLException {
            return dao.getAll();
        }

        public void updateMenuItem(MenuItem item) throws Exception {
            if (dao.getById(item.getId()) == null) {
                throw new ResourceNotException("Menu item not found for id " + item.getId());
            }
            dao.update(item);
        }

        public void deleteMenuItem(int id) throws Exception {
            if (dao.getById(id) == null) {
                throw new ResourceNotException("Menu item not found for id " + id);
            }
            dao.delete(id);
        }
    }


