package com.eija.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static Connection getConnection(){
        DatabaseConfig.getDatabaseConfig();
        Connection connection = null;
        try{
            connection = DriverManager.getConnection(DatabaseConfig.getUrl(), DatabaseConfig.getUser(), DatabaseConfig.getPassword());
        }catch (SQLException e){
            System.out.println("A database error has occured: " + e.getErrorCode());
            System.exit(1);
        }
        return connection;
    }
}
