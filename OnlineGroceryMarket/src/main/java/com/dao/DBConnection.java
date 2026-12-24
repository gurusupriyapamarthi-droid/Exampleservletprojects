package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/onlinegrocery";
        String username = "root";
        String password = "root";

        return DriverManager.getConnection(
            url, username, password
        );
    }
}