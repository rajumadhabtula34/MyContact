package com.mycontacts.uc7;

import java.util.ArrayList;
import java.util.List;

import com.mycontacts.uc4.Contact;

public class ContactService {

    private List<Contact> contacts = new ArrayList<>();

    private List<ContactObserver> observers =
            new ArrayList<>();

    public void addObserver(ContactObserver observer) {

        observers.add(observer);

    }

    public void addContact(Contact contact) {

        contacts.add(contact);

    }

    public void deleteContact(Contact contact) {

        if (contacts.remove(contact)) {

            System.out.println(
                    "Contact Deleted Successfully.");

            notifyObservers(contact);

        } else {

            System.out.println(
                    "Contact Not Found.");

        }

    }

    private void notifyObservers(Contact contact) {

        for (ContactObserver observer : observers) {

            observer.update(contact);

        }

    }

}