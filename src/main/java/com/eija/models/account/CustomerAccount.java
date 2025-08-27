package com.eija.models.account;

public class CustomerAccount {
    /**
     * <p>
     * Stores customer's information
     * </p>
     */
    static private String username;
    static private String password;
    static private String fullName;
    static private int id;
    static private String address;
    static private String phoneNum;
    static private int age;

    /**
     * <p>
     * Data for the currently logged-in customer
     * </p>
     * @param _id customer's unique ID
     * @param _username customer's username
     * @param _password customer's password
     * @param _fullName customer's full name
     * @param _address customer's address
     * @param _phoneNum customer's phone number
     * @param _age customer's age
     */
    public static void setCustomerSession(int _id, String _username, String _password, String _fullName, String _address, String _phoneNum, int _age){
        username = _username;
        id = _id;
        password = _password;
        fullName = _fullName;
        address = _address;
        phoneNum = _phoneNum;
        age = _age;
    }

    /**
     * <p>
     *     This returns the customer's ID.
     * </p>
     * @return the id
     */
    public static int getId(){
        return id;
    }

    /**
     * <p>
     *     This returns the customer's full name.
     * </p>
     * @return the fullName
     */
    public static String getFullName(){
        return fullName;
    }

    /**
     * <p>
     *     This returns the customer's password.
     * </p>
     * @return the password
     */
    public static String getPassword(){
        return password;
    }

    /**
     * <p>
     *     This returns the customer's username.
     * </p>
     * @return the username
     */
    public static String getUsername(){
        return username;
    }

    /**
     * <p>
     *     This returns the customer's address.
     * </p>
     * @return the address
     */
    public static String getAddress(){
        return address;
    }

    /**
     * <p>
     *     This returns the customer's phone number.
     * </p>
     * @return the phoneNum
     */
    public static String getPhoneNum(){
        return phoneNum;
    }

    /**
     * <p>
     *     This returns the customer's age.
     * </p>
     * @return the age
     */
    public static int getAge(){
        return age;
    }

}
