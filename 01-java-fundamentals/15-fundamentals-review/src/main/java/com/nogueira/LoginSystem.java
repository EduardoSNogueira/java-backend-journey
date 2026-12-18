package com.nogueira;

import java.util.Scanner;

public class LoginSystem {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "java123";
    private static final int MAX_ATTEMPTS = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean authenticated = false;
        int attempts = 0;

        System.out.println("==== LOGIN SYSTEM ====");

        do {
            System.out.print("Username: ");
            String username = sc.nextLine();
            System.out.print("Password: ");
            String password = sc.nextLine();

            attempts++;

            if (username.equals(USERNAME) && password.equals(PASSWORD)) {
                authenticated = true;
            } else {
                System.out.printf("Access denied.%n" +
                        "Remaining attempts: %d%n", MAX_ATTEMPTS - attempts);
            }

        } while (attempts < MAX_ATTEMPTS && !authenticated);

        if (authenticated) {
            System.out.printf("Access granted. Welcome, %s!%n", USERNAME);
        } else {
            System.out.println("Access blocked");
        }
        sc.close();
    }
}
