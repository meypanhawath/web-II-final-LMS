package com.istad.library.util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    public static Integer getInteger(String label) {
        System.out.print(label + ": ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            System.out.print(label + ": ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume new line
        return value;
    }

    public static String getText(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine();
    }
}