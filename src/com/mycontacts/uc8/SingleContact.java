package com.mycontacts.uc8;

import com.mycontacts.uc4.Contact;

public class SingleContact implements ContactComponent {

    private Contact contact;

    public SingleContact(Contact contact) {
        this.contact = contact;
    }

    @Override
    public void display() {

        System.out.println(contact);

    }

}