package com.eija.models.account;

public class DoctorAccount {
    static private String username;
    static private String password;
    static private String fullName;
    static private int id;
    static private String phoneNum;
    static private int age;

    public static void setDoctorSession(int _id, String _username, String _password, String _fullName, String _phoneNum){
        username = _username;
        id = _id;
        password = _password;
        fullName = _fullName;
        phoneNum = _phoneNum;
    }

    public static int getId(){
        return id;
    }

    public static String getFullName(){
        return fullName;
    }

    public static String getPassword(){
        return password;
    }

    public static String getUsername(){
        return username;
    }

    public static String getPhoneNum(){
        return phoneNum;
    }
}
