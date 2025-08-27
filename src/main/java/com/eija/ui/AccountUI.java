package com.eija.ui;

import com.eija.models.account.CustomerAccount;

public class AccountUI {
    /**
     * <p>
     *     This displays the current user's account details
     * </p>
     */
    static void showAccountDetails(){
        System.out.println("\n+-------------------------------------+");
        System.out.println("|  ⚙️ MediBuddy - Account Details ⚙️  |");
        System.out.println("+-------------------------------------+");
        System.out.printf(" ➤ Full name    : %s\n", CustomerAccount.getFullName());
        System.out.printf(" ➤ Username     : %s\n", CustomerAccount.getUsername());
        System.out.printf(" ➤ Account ID   : %d\n", CustomerAccount.getId());
        System.out.printf(" ➤ Age          : %d\n", CustomerAccount.getAge());
        System.out.printf(" ➤ Address      : %s\n", CustomerAccount.getAddress());
        System.out.printf(" ➤ Phone number : +639%s\n", CustomerAccount.getPhoneNum());
        System.out.println("+-------------------------------------+");
    }
}
