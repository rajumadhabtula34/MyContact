package com.mycontacts.uc7;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc4.Person;

public class Main {

    public static void main(String[] args) {

        ContactService service =
                new ContactService();

        service.addObserver(
                new NotificationObserver());

        service.addObserver(
                new AuditObserver());

        Contact contact =
                new Person(
                        "Ram",
                        "9876543210",
                        "ram@gmail.com");

        service.addContact(contact);

        service.deleteContact(contact);

    }

}