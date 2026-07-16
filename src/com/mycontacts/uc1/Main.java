package com.mycontacts.uc1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService service = new UserService();

        while (true) {

            System.out.println("\n===== MyContacts =====");

            System.out.println("1.Register User");
            System.out.println("2.View Users");
            System.out.println("3.Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.registerUser();
                    break;

                case 2:
                    service.displayUsers();
                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }

        }

    }

}