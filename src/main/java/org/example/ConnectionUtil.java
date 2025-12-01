package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionUtil {

    public Connection getConnection(String dbname, String user, String pass) {
        Connection conn = null;
        String url = "jdbc:postgresql://localhost:5432/" + dbname;

        try {
            Class.forName("org.postgresql.Driver");

            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected to database successfully");
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }

        return conn;
    }
}
