package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static String url="jdbc:mysql://localhost:3306/restaurant_data";
    static String un="root";
    static String pwd="vaishu";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url,un,pwd);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
