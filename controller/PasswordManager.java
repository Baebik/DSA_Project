package controller;

import model.User;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class PasswordManager {
    private static final String FILE = "credential.csv";
    public static ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (Scanner reader = new Scanner(new File(FILE))) {
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                if (parts.length == 3) {
                    users.add(new User(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {

        }
        return users;
    }
    public static boolean saveUser(User user) {
        try (FileWriter writer = new FileWriter(FILE, true)) {
            writer.write(user.getFirstName() + "," + user.getLastName() + ","
                    + user.getPassword() + "\n");
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}