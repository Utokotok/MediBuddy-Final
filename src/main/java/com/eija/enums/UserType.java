package com.eija.enums;

public enum UserType {
    CUSTOMER(0),
    DOCTOR(1);

    final int userType;

    UserType(int userType){
        this.userType = userType;
    }
}
