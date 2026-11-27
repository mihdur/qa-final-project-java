package com.mihdur.homework;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private List<User> users = new ArrayList<>();

    public void addUser(User user) throws InvalidUserDataException {

        if (user == null) {
            throw new InvalidUserDataException(
                    "Utilizatorul nu poate fi null.");
        }

        if (user.getUsername() == null
                || user.getUsername().length() < 3) {

            throw new InvalidUserDataException(
                    "Numele de utilizator trebuie sa contina cel putin 3 caractere.");
        }

        if (user.getAge() < 0) {
            throw new InvalidUserDataException(
                    "Varsta nu poate fi negativa.");
        }

        users.add(user);
    }

    public List<User> getUsers() {
        return users;
    }
}