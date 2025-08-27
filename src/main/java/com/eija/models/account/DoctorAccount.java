package com.eija.models.account;

public class DoctorAccount {
    /**
     * <p>
     * Stores doctor's information
     */
    static private String username;
    static private String password;
    static private String fullName;
    static private int id;
    static private String phoneNum;
    static private int age;

    /**
     * <p>
     * Data for the currently logged-in doctor.
     * </p>
     * @param _id doctor's ID
     * @param _username doctor's username
     * @param _password doctor's password
     * @param _fullName doctor's fullname
     */
    public static void setDoctorSession(int _id, String _username, String _password, String _fullName){
        username = _username;
        id = _id;
        password = _password;
        fullName = _fullName;
    }

    /**
     * <p>
     *     This returns the doctor's ID.
     * </p>
     * @return the id
     */
    public static int getId(){
        return id;
    }

    /**
     * <p>
     *     This returns the doctor's full name.
     * </p>
     * @return the fullName
     */
    public static String getFullName(){
        return fullName;
    }

    /**
     * <p>
     *     This returns the doctor's password.
     * </p>
     * @return the password
     */
    public static String getPassword(){
        return password;
    }

    /**
     * <p>
     *     This returns the doctor's username.
     * </p>
     * @return the username
     */
    public static String getUsername(){
        return username;
    }
}
