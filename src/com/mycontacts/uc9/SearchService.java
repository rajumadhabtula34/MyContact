package com.mycontacts.uc9;

import java.util.List;

import com.mycontacts.uc4.Contact;

public class SearchService {

    public void search(List<Contact> contacts,
                       Specification specification) {

        boolean found = false;

        for (Contact contact : contacts) {

            if (specification.isSatisfied(contact)) {

                System.out.println(contact);

                System.out.println("----------------");

                found = true;
            }

        }

        if (!found) {

            System.out.println("No Contact Found.");

        }

    }

}