package com.mycontacts.uc4;

import java.util.Scanner;

import com.mycontacts.uc1.FreeUser;
import com.mycontacts.uc1.PasswordUtil;

import uc2_authentication.SessionManager;

public class Main {

    public static void main(String[] args) {

        SessionManager.getInstance().login(

                new FreeUser(
                        "Ram",
                        "ram@gmail.com",
                        PasswordUtil.hashPassword("1234"))

        );

        Scanner sc = new Scanner(System.in);

        ContactService service =
                new ContactService();

        System.out.println(
                "Logged User : "
                        + SessionManager
                        .getInstance()
                        .getCurrentUser()
                        .getName());

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Phone : ");
        String phone = sc.nextLine();

        System.out.print("Email : ");
        String email = sc.nextLine();

        System.out.println("1.Person");
        System.out.println("2.Organization");

        int choice = sc.nextInt();

        Contact contact =
                new ContactBuilder()

                        .setName(name)

                        .setPhone(phone)

                        .setEmail(email)

                        .build(choice);

        service.addContact(contact);

        System.out.println();

        service.viewContacts();

        sc.close();

    }

}
