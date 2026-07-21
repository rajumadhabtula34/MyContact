package com.mycontacts.uc10;

import java.util.ArrayList;
import java.util.List;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc4.Organization;
import com.mycontacts.uc4.Person;

public class Main {

    public static void main(String[] args) {

        List<Contact> contacts =
                new ArrayList<>();

        contacts.add(new Person(
                "Rahul",
                "9999999999",
                "rahul@gmail.com"));

        contacts.add(new Person(
                "Ram",
                "9876543210",
                "ram@gmail.com"));

        contacts.add(new Organization(
                "Google",
                "1800200",
                "support@google.com"));

        FilterService service =
                new FilterService(
                        new SortByName());

        System.out.println("Sort By Name\n");

        service.display(contacts);

        System.out.println();

        service.setStrategy(
                new SortByEmail());

        System.out.println("Sort By Email\n");

        service.display(contacts);

    }

}
