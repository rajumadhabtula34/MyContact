package com.mycontacts.uc1;

import java.util.ArrayList;
import java.util.Scanner;

public class UserService {

    private ArrayList<User> users = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    public void registerUser() {

        System.out.println("Enter Name");
        String name = sc.nextLine();

        if (!name.matches("[A-Za-z ]{3,}")) {
            System.out.println("Invalid Name");
            return;
        }

        System.out.println("Enter Email");
        String email = sc.nextLine();

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Invalid Email");
            return;
        }

        System.out.println("Enter Password");
        String password = sc.nextLine();

        String hashedPassword = PasswordUtil.hashPassword(password);

        System.out.println("1.Free User");
        System.out.println("2.Premium User");

        int choice = sc.nextInt();
        sc.nextLine();

        String type = choice == 2 ? "Premium" : "Free";

        User user = new UserBuilder()
                .setName(name)
                .setEmail(email)
                .setPassword(hashedPassword)
                .build(type);

        users.add(user);

        System.out.println("\nRegistration Successful\n");
    }

    public void displayUsers() {

        for (User u : users) {
            System.out.println("----------------");
            System.out.println(u);
        }

    }

}