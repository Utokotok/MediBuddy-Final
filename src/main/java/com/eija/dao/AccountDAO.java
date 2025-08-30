package com.eija.dao;

import java.sql.*;

import com.eija.models.account.DoctorAccount;
import com.eija.utilities.DatabaseConnection;
import com.eija.models.account.CustomerAccount;
import com.eija.utilities.DatabaseError;
/**
 * Data Access Object (DAO) for customer accounts.
 * <p>
 * Provides methods for saving new accounts, authenticating user logins,
 * and setting customer session data after successful login.
 * </p>
 */
public class AccountDAO {
    /**
     * Saves a new customer account to the database.
     * <p>
     * Inserts the provided user details into the {@code customer_account} table.
     * If the username already exists, account creation fails.
     * </p>
     *
     * @param username    desired username (must be unique)
     * @param password    account password
     * @param fullName    customer's full name
     * @param age         customer's age
     * @param address     customer's address
     * @param phoneNumber customer's phone number
     * @return {@code true} if the account was saved, {@code false} if the username already exists or an error occurs
     * @throws SQLException if a database error occurs
     */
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
            System.out.println("--------------------------------------");
            System.out.println("        ❗Duplicate username❗");
            System.out.println("\n--------------------------------------");
            System.out.println("  ⚠️ Account creation terminated ⚠️");
            System.out.println("--------------------------------------");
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
     * Authenticates a user login by verifying username and password.
     * <p>
     * If authentication succeeds, the account details are loaded into
     * the session via {@link #setCustomerSession(Connection connection, String username, String password)}.
     * </p>
     *
     * @param username input username
     * @param password input password
     * @return {@code true} if credentials are valid, otherwise {@code false}
     * @throws SQLException if a database error occurs
     */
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

    /**
     * Authenticates a doctor login by verifying username and password.
     * <p>
     * If authentication succeeds, the account details are loaded into
     * the session via {@link #setDoctorSession(Connection, String, String)}.
     * </p>
     *
     * @param username input username
     * @param password input password
     * @return {@code true} if credentials are valid, otherwise {@code false}
     */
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
     * Loads customer session data after successful login.
     * <p>
     * Retrieves the full account details from {@code customer_account}
     * and sets them into {@link CustomerAccount}.
     * </p>
     *
     * @param connection active SQL connection
     * @param username   input username
     * @param password   input password
     * @throws SQLException if a database error occurs
     */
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

    /**
     * Loads doctor session data after successful login.
     * <p>
     * Retrieves the doctor details from {@code doctor_account}
     * and sets them into {@link DoctorAccount}.
     * </p>
     *
     * @param connection active SQL connection
     * @param username   input username
     * @param password   input password
     * @throws SQLException if a database error occurs
     */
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
