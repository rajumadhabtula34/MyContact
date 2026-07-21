package com.mycontacts.uc5;

import com.mycontacts.uc4.Contact;

public class UpperCaseDecorator extends ContactDecorator {

    private Contact contact;

    public UpperCaseDecorator(ContactDisplay display,
                              Contact contact) {

        super(display);
        this.contact = contact;
    }

    @Override
    public void display() {

        System.out.println("Name  : "
                + contact.getName().toUpperCase());

        System.out.println("Phone : "
                + contact.getPhoneNumber());

        System.out.println("Email : "
                + contact.getEmail());

    }

}
