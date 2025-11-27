package com.studentmanagement.util;

import java.util.Scanner;
import java.util.regex.Pattern;

public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                if (value >= min && value <= max) return value;
            } else {
                sc.nextLine();
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    public static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Input cannot be empty.");
        }
    }

    private static String readValidatedString(String prompt, String regex, String errorMsg) {
        while (true) {
            String input = readString(prompt);
            if (Pattern.matches(regex, input)) return input;
            System.out.println(errorMsg);
        }
    }

    public static String readName(String prompt) {
        return readValidatedString(prompt,
                "^[a-zA-Z\\s'-]+$",
                "Invalid name. Use only letters, spaces, hyphens, apostrophes.");
    }

    public static String readCourseCode(String prompt) {
        return readValidatedString(prompt,
                "^[A-Z0-9]{2,10}$",
                "Invalid course code. Use 2-10 uppercase letters/digits.");
    }
}
