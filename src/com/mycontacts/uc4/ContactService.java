package com.mycontacts.uc4;

import java.util.ArrayList;
import java.util.List;

public class ContactService {

    private List<Contact> contacts =
            new ArrayList<>();

    public void addContact(Contact contact) {

        contacts.add(contact);

        System.out.println(
                "Contact Created Successfully.");

    }

    public void viewContacts() {

        for (Contact contact : contacts) {

            System.out.println("----------------");

            System.out.println(contact);

        }

    }

}
