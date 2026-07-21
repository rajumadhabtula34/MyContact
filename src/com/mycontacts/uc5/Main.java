package com.mycontacts.uc5;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc4.Person;

public class Main {

    public static void main(String[] args) {

        Contact contact =
                new Person(
                        "Ram",
                        "9876543210",
                        "ram@gmail.com");

        System.out.println("Normal Display\n");

        ContactDisplay basic =
                new BasicDisplay(contact);

        basic.display();

        System.out.println("\nUppercase Display\n");

        ContactDisplay upper =
                new UpperCaseDecorator(
                        basic,
                        contact);

        upper.display();

        System.out.println("\nMasked Email Display\n");

        ContactDisplay mask =
                new MaskEmailDecorator(
                        basic,
                        contact);

        mask.display();

    }

}