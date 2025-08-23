package com.eija.dao;

import java.sql.*;

import com.eija.models.account.DoctorAccount;
import com.eija.utilities.DatabaseConnection;
import com.eija.models.account.CustomerAccount;
import com.eija.utilities.DatabaseError;

public class AccountDAO {
    /**
     * <p>This function saves a new account to the database</p>
     * @return returns true if successfully saved, false if there is a duplicate username
     * */
    public static boolean saveNewAccount(String username, String password, String fullName, int age, String address, String phoneNumber) throws SQLException {
        String SQLStatement = "insert into customer_account (username, password, full_name, age, address, phone_number) values (?, ?, ?, ?, ?, ?);";
        Connection SQLConnection = DatabaseConnection.getConnection();

        try{
            PreparedStatement statement = SQLConnection.prepareStatement(SQLStatement);
            statement.setString(1, username);
            statement.setString(2, password);
            statement.setString(3, fullName);
            statement.setInt(4, age);
            statement.setString(5, address);
            statement.setString(6, phoneNumber);
            statement.executeUpdate();
        } catch(SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate username");
            System.out.println("==========================================");
            return false;
        } catch (SQLException e) {
            DatabaseError.showError("Error saving new account", e.getErrorCode());
            return false;
        }finally {
            SQLConnection.close();
        }
        return true;
    }

    /**
     * <p>
     *     Checks if username exists.
     * </p>
     * @return returns the password of the username if it exists, null if not
     * */
    public static boolean authLogin(String username, String password) throws SQLException {
        try{
            Connection connection = DatabaseConnection.getConnection();
            String SQLStatement = "SELECT * FROM customer_account WHERE username = ? AND password = ?";
            PreparedStatement statement = connection.prepareStatement(SQLStatement);
            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                setCustomerSession(connection, username, password);
            } else {
                return false;
            }
        }catch (SQLException e){
            DatabaseError.showError("Error fetching account information", e.getErrorCode());
            return false;
        }
        return true;
    }

    public static boolean doctorLogin(String username, String password) {
        try{
            Connection connection = DatabaseConnection.getConnection();
            String SQLStatement = "SELECT * FROM doctor_account WHERE username = ? AND password = ?";
            PreparedStatement statement = connection.prepareStatement(SQLStatement);
            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();
            if (result.next()) {
                setDoctorSession(connection, username, password);
            } else {
                return false;
            }
        }catch (SQLException e){
            DatabaseError.showError("Error fetching account information", e.getErrorCode());
            return false;
        }
        return true;
    }


    /**
     * <p>
     *     This is a function for encoding a customer account information to static attributes of CustomerAccount, given that the username and password is a match.
     * </p>
     * @param connection instance of a sql connection
     * @param username input username
     * @param password input password
     * */
    private static void setCustomerSession(Connection connection, String username, String password) throws SQLException{
        try{
            String query = "select * from customer_account where username = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, username);
            ResultSet result = statement.executeQuery();

            int id = 0;
            String fullName = "";
            int age = 0;
            String address = "";
            String phoneNumber = "";

            if(result.next()){
                id = result.getInt("id");
                fullName = result.getString("full_name");
                age = result.getInt("age");
                address = result.getString("address");
                phoneNumber = result.getString("phone_number");
            }
            CustomerAccount.setCustomerSession(id, username, password, fullName, address, phoneNumber, age);
        } catch (SQLException e){
            DatabaseError.showError("Error fetching account information", e.getErrorCode());
        }finally {
            connection.close();
        }
    }

    private static void setDoctorSession(Connection connection, String username, String password) throws SQLException{
        try{
            String query = "select * from doctor_account where username = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, username);
            ResultSet result = statement.executeQuery();

            int id = 0;
            String fullName = "";

            if(result.next()){
                id = result.getInt("doctor_id");
                fullName = result.getString("full_name");
            }
            DoctorAccount.setDoctorSession(id, username, password, fullName);
        } catch (SQLException e){
            DatabaseError.showError("Error fetching account information", e.getErrorCode());
        }finally {
            connection.close();
        }
    }


}
