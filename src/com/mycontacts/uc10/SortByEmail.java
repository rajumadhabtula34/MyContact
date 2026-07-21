package com.mycontacts.uc10;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.mycontacts.uc4.Contact;

public class SortByEmail implements FilterStrategy {

    @Override
    public void sort(List<Contact> contacts) {

        Collections.sort(contacts,
                Comparator.comparing(Contact::getEmail));

    }

}