package com.mycontacts.uc5;

import com.mycontacts.uc4.Contact;

public class BasicDisplay implements ContactDisplay {

    private Contact contact;

    public BasicDisplay(Contact contact) {
        this.contact = contact;
    }

    @Override
    public void display() {

        System.out.println("Name  : " + contact.getName());
        System.out.println("Phone : " + contact.getPhoneNumber());
        System.out.println("Email : " + contact.getEmail());

    }
}