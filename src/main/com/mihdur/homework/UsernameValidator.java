package com.mihdur.homework;

import java.util.Scanner;

public class UsernameValidator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String username;
        boolean isValid;

        do {
            System.out.print("Introdu un username: ");
            username = scanner.nextLine();

            isValid = true;

            // Regula 1 - lungime
            if (username.length() < 6 || username.length() > 12) {
                System.out.println("Eroare: Username-ul trebuie sa aiba intre 6 si 12 caractere.");
                isValid = false;
            } else {

                boolean hasSpace = false;
                boolean hasDigit = false;

                // Regula 2 si 3 - folosind for
                for (int i = 0; i < username.length(); i++) {
                    char c = username.charAt(i);

                    if (c == ' ') {
                        hasSpace = true;
                        break;
                    }

                    if (Character.isDigit(c)) {
                        hasDigit = true;
                    }
                }

                if (hasSpace) {
                    System.out.println("Eroare: Username-ul nu poate contine spatii.");
                    isValid = false;
                } else if (!hasDigit) {
                    System.out.println("Eroare: Username-ul trebuie sa contina cel putin o cifra.");
                    isValid = false;
                }
            }

        } while (!isValid);

        System.out.println("Username acceptat: " + username);

        scanner.close();
    }
}