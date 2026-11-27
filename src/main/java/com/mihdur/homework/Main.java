package com.mihdur.homework;

public class Main {

    public static void main(String[] args) {

        UserRepository repository = new UserRepository();

        try {
            User user1 = new User("testuser", 25);
            repository.addUser(user1);

            System.out.println(
                    "Utilizator adaugat cu succes: "
                            + user1.getUsername());

        } catch (InvalidUserDataException e) {
            System.out.println(
                    "Eroare: " + e.getMessage());
        }

        try {
            AdminUser admin = new AdminUser(
                    "admin",
                    30,
                    "full_access");

            repository.addUser(admin);

            System.out.println(
                    "Administrator adaugat cu succes: "
                            + admin.getUsername());

        } catch (InvalidUserDataException e) {
            System.out.println(
                    "Eroare: " + e.getMessage());
        }

        try {
            User user2 = new User("ab", 22);

            repository.addUser(user2);

            System.out.println(
                    "Utilizator adaugat cu succes: "
                            + user2.getUsername());

        } catch (InvalidUserDataException e) {
            System.out.println(
                    "Eroare: " + e.getMessage());
        }

        try {
            User user3 = new User("baduser", -5);

            repository.addUser(user3);

            System.out.println(
                    "Utilizator adaugat cu succes: "
                            + user3.getUsername());

        } catch (InvalidUserDataException e) {
            System.out.println(
                    "Eroare: " + e.getMessage());
        }

        System.out.println("\nLista utilizatorilor valizi:");

        for (User user : repository.getUsers()) {

            System.out.println(
                    "Utilizator: "
                            + user.getUsername()
                            + ", Varsta: "
                            + user.getAge());
        }
    }
}