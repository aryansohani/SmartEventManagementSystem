package com.aryan.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {


private static final String URL = "jdbc:mysql://localhost:3306/eventdb";
private static final String USER = "root";
private static final String PASSWORD = "root"; // change if your password is different

private static Connection connection = null;

public static Connection getConnection() {

    try {
        if (connection == null || connection.isClosed()) {

            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully!");
        }

    } catch (ClassNotFoundException | SQLException e) {
        e.printStackTrace();
    }

    return connection;
}


}
