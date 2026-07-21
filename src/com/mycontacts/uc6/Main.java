package com.mycontacts.uc6;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc4.Person;

public class Main {

    public static void main(String[] args) {

        Contact contact =
                new Person(
                        "Ram",
                        "9876543210",
                        "ram@gmail.com");

        System.out.println("Before Edit");

        System.out.println(contact);

        EditCommand command =
                new EditContactCommand(
                        contact,
                        "Rahul",
                        "9999999999",
                        "rahul@gmail.com");

        UndoManager manager =
                new UndoManager();

        manager.execute(command);

        System.out.println();

        System.out.println("After Edit");

        System.out.println(contact);

        manager.undo();

        System.out.println();

        System.out.println("After Undo");

        System.out.println(contact);

    }

}