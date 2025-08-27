package com.eija.utilities;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
                    System.out.println("❗ Please select a valid product ID ❗");
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("❗ Please select a valid product ID ❗");
            }
        }
    }

    /**
     * <p>
     *     Prompts the user to enter a valid product ID.
     *     User must input 0.
     * </p>
     * @param prompt message shown to the user
     * @return input which is the product ID
     */
    public static int getZero(String prompt){
        int input;
        while(true){
            try{
                System.out.print(prompt);
                input = scanner.nextInt();
                if(input == 0 ){
                    return input;
                } else{
                    System.out.println("❗ Please select a valid product ID ❗");
                }
            } catch (InputMismatchException e) {
                flushScanner();
                System.out.println("❗ Invalid input. Please enter a number ❗");
            }
        }
    }

    /**
     * <p>
     *      Prompts the user to enter a valid integer.
     * </p>
     * @param prompt a string that is displayed to the user
     * @return valid integer entered by the user
     */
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

    public static String getValidAuthInput(){
        String username = getValidString();
        Pattern pattern = Pattern.compile(".*[A-Z].*");
        Matcher matcher = pattern.matcher(username);
        if(matcher.matches()){
            System.out.println("❗ Username and password are not case-sensitive ❗");
            return null;
        } else{
            return username;
        }
    }

    /**
     * <p>
     *      Trims leading and trailing whitespace
     * </p>
     * @return trimmed string entered by user
     */
    public static String getValidString(){
        return scanner.nextLine().trim();
    }

    /**
     * <p>
     *     For clearing the scanner buffer and avoiding left over input
     * </p>
     */
    public static void flushScanner(){
        scanner.nextLine();
    }

}
