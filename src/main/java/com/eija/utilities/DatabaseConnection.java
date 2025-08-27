package com.eija.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    /**
     * <p>
     *     Used to establish connection between Java to the SQL database
     * </p>
     * @return connection if successfully connected to the database || null if it fails
     */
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
