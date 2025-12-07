package gymmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {

    // METHOD TO CONNECT TO MYSQL DATABASE
    public static Connection getConnection() {
        Connection con = null;

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/db_gms?useSSL=false&serverTimezone=UTC&autoReconnect=true",
                    "root",
                    ""
            );

            System.out.println("DATABASE CONNECTED SUCCESSFULLY");

        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("DATABASE CONNECTION ERROR: " + ex.getMessage());
        }

        return con;
    }
}
