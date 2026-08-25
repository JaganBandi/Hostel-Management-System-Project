package com.campusstay.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://campusstay-mysql:3306/campusstay";

    private static final String USERNAME = "campususer";

    private static final String PASSWORD = "Campus@123";

    public static Connection getConnection() {

        Connection connection = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

        } catch (Exception e) {

            e.printStackTrace();

        }

        return connection;
    }
}
