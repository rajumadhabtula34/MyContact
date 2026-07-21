package com.mycontacts.uc5;

import com.mycontacts.uc4.Contact;

public class MaskEmailDecorator extends ContactDecorator {

    private Contact contact;

    public MaskEmailDecorator(ContactDisplay display,
                              Contact contact) {

        super(display);
        this.contact = contact;
    }

    @Override
    public void display() {

        String email = contact.getEmail();

        int index = email.indexOf("@");

        String masked =
                email.charAt(0)
                        + "***"
                        + email.substring(index);

        System.out.println("Name  : "
                + contact.getName());

        System.out.println("Phone : "
                + contact.getPhoneNumber());

        System.out.println("Email : "
                + masked);

    }

}