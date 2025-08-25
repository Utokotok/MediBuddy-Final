package com.eija.utilities;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InputHelper {
    static Scanner scanner = new Scanner(System.in);

    /**
     * <p>
     *     Repeatedly asks a user to input a number in a given range.
     * </p>
     * @param prompt A string representing the prompt.
     * @param min An integer representing lower limit.
     * @param max An integer representing max limit.
     * @return An integer in range of min and max.
     * */
    public static int getRangedInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = scanner.nextInt();
                if (input >= min && input <= max) return input;
                System.out.println("❗ Please enter a number between " + min + " and " + max + " ❗");
                System.out.println("------------------------------------------");
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("------------------------------------------");
                System.out.println("❗ Invalid input. Please enter a number ❗");
            }
        }
    }

    /**
     * <p>
     *     Repeatedly asks a user to input a number in a given range.
     * </p>
     * @param prompt A string representing the prompt.
     * @param min An integer representing lower limit.
     * @return An integer in range of min and max.
     * */
    public static int getRangedInt(String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = scanner.nextInt();
                if (input >= min) return input;
                System.out.println("❗ Please enter a number greater than " + min + " ❗\n");
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("❗ Invalid input. Please enter a number ❗\n");
            }
        }
    }

    /**
     * <p>
     *     Repeatedly asks the user for zero, and an integer from the arraylist.
     * </p>
     * @param prompt A string representing the prompt.
     * @param list An arraylist containing all valid integers.
     * @return Either 0 (taken as return) or an integer from the arraylist.
     * */
    public static int getValidProductId(String prompt, ArrayList<Integer> list){
        while (true) {
            System.out.print(prompt);
            try{
                int input = scanner.nextInt();
                if(list.contains(input) || input == 0){
                    return input;
                } else{
                    throw new Exception();
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("❗ Please select a valid product ID ❗");
            } catch (Exception e) {
                System.out.println("❗ Please select a valid product ID ❗");
            }
        }
    }

    public static int getValidInt(String prompt){
        int input = 0;
        System.out.print(prompt);
        try {
            input = scanner.nextInt();
            return input;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("------------------------------------------");
            System.out.println("❗ Invalid input. Please enter a number ❗");
            return -1;
        }
    }

    public static String getValidString(){
        return scanner.nextLine().trim();
    }

    public static void flushScanner(){
        scanner.nextLine();
    }

}
