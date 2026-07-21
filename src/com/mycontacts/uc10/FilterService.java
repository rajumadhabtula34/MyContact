package com.mycontacts.uc10;

import java.util.List;

import com.mycontacts.uc4.Contact;

public class FilterService {

    private FilterStrategy strategy;

    public FilterService(FilterStrategy strategy) {

        this.strategy = strategy;

    }

    public void setStrategy(FilterStrategy strategy) {

        this.strategy = strategy;

    }

    public void display(List<Contact> contacts) {

        strategy.sort(contacts);

        for (Contact contact : contacts) {

            System.out.println(contact);

            System.out.println("----------------");

        }

    }

}