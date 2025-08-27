package com.eija.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DatabaseConfig {
    private static String url;
    private static String user;
    private static String password;

    /**
     * <p>This function fetches url, user, and password configuration of database</p>
     * */
    public static void getDatabaseConfig(){
        InputStream stream = null;
        Properties databaseProperties = new Properties();

        try{
            stream = DatabaseConfig.class.getClassLoader().getResourceAsStream("database.properties");
            databaseProperties.load(stream);
        } catch (IOException e) {
            System.out.println("database properties not found. Exiting...");
            System.out.println(e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.out.println("An error has occured: " + e.getMessage() + ". Exiting...");
            System.exit(1);
        }

        url = databaseProperties.getProperty("url");
        user = databaseProperties.getProperty("username");
        password = databaseProperties.getProperty("password");
    }

    /**
     * <p>
     *     Gets the URL of database
     * </p>
     * @return database connection URL as string
     */
    public static String getUrl(){
        getDatabaseConfig();
        return url;
    }

    /**
     * <p>
     *     Gets the username of database
     * </p>
     * @return database username as string
     */
    public static String getUser(){
        getDatabaseConfig();
        return user;
    }

    /**
     * <p>
     *     Gets the password of the database
     * </p>
     * @return database password as string
     */
    public static String getPassword(){
        getDatabaseConfig();
        return password;
    }
}
