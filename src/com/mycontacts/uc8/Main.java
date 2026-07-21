package com.mycontacts.uc8;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc4.Organization;
import com.mycontacts.uc4.Person;

public class Main {

    public static void main(String[] args) {

        Contact ram =
                new Person(
                        "Ram",
                        "9876543210",
                        "ram@gmail.com");

        Contact rahul =
                new Person(
                        "Rahul",
                        "9999999999",
                        "rahul@gmail.com");

        Contact google =
                new Organization(
                        "Google",
                        "1800200",
                        "support@google.com");

        SingleContact c1 =
                new SingleContact(ram);

        SingleContact c2 =
                new SingleContact(rahul);

        SingleContact c3 =
                new SingleContact(google);

        ContactGroup friends =
                new ContactGroup("Friends");

        friends.add(c1);

        friends.add(c2);

        ContactGroup companies =
                new ContactGroup("Companies");

        companies.add(c3);

        ContactGroup allContacts =
                new ContactGroup("All Contacts");

        allContacts.add(friends);

        allContacts.add(companies);

        BulkService service =
                new BulkService();

        service.print(allContacts);

    }

}