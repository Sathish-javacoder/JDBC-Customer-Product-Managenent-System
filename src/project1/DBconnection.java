package project1;

import java.sql.*;

public class DBconnection {

    public Connection con;

    public DBconnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/db";
        String username = "root";
        String password = "#Sathish1";

        con = DriverManager.getConnection(url, username, password);
        System.out.println("Database connected successfully!");
    }
}

