package com.eija.models.account;

public class CustomerAccount {
    static private String username;
    static private String password;
    static private String fullName;
    static private int id;
    static private String address;
    static private String phoneNum;
    static private int age;

    public static void setCustomerSession(int _id, String _username, String _password, String _fullName, String _address, String _phoneNum, int _age){
        username = _username;
        id = _id;
        password = _password;
        fullName = _fullName;
        address = _address;
        phoneNum = _phoneNum;
        age = _age;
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

    public static String getAddress(){
        return address;
    }

    public static String getPhoneNum(){
        return phoneNum;
    }

    public static int getAge(){
        return age;
    }

}
