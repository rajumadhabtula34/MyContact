package com.mycontacts.uc8;

import java.util.ArrayList;
import java.util.List;

public class ContactGroup implements ContactComponent {

    private String groupName;

    private List<ContactComponent> contacts =
            new ArrayList<>();

    public ContactGroup(String groupName) {
        this.groupName = groupName;
    }

    public void add(ContactComponent contact) {

        contacts.add(contact);

    }

    public void remove(ContactComponent contact) {

        contacts.remove(contact);

    }

    @Override
    public void display() {

        System.out.println();

        System.out.println("Group : " + groupName);

        System.out.println("-------------------");

        for (ContactComponent contact : contacts) {

            contact.display();

            System.out.println();

        }

    }

}