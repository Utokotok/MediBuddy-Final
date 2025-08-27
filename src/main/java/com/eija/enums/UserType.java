package com.eija.enums;

/**
 * Enumeration representing different types of users in the system.
 * <p>
 * Each user type is associated with an integer value for easier
 * storage and retrieval in the database.
 * </p>
 */
public enum UserType {
    /** Represents the customer user. */
    CUSTOMER(0),
    /** Represents the doctor user. */
    DOCTOR(1);

    /** integer value*/
    final int userType;

    /**
     * @param userType the integer value of the user type
     */
    UserType(int userType){
        this.userType = userType;
    }
}
