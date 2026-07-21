package com.mycontacts.uc12;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc4.Person;
import com.mycontacts.uc11.Tag;
import com.mycontacts.uc11.TagFactory;

public class Main {

    public static void main(String[] args) {

        Contact contact =
                new Person(
                        "Ram",
                        "9876543210",
                        "ram@gmail.com");

        Tag tag =
                TagFactory.getTag("Work");

        ContactTagService service =
                new ContactTagService();

        service.applyTag(contact, tag);

        System.out.println();

        System.out.println("Applied Tags");

        System.out.println(contact.getTags());

    }

}