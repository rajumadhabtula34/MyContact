package com.mycontacts.uc4;

public class ContactFactory {

    public static Contact createContact(
            int choice,
            String name,
            String phone,
            String email) {

        if (choice == 1) {

            return new Person(name, phone, email);

        }

        return new Organization(name, phone, email);

    }

}