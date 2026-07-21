package com.mycontacts.uc12;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc11.Tag;

public class ContactValidationHandler extends Handler {

    @Override
    public void handle(Contact contact,
                       Tag tag) {

        if (contact == null) {

            System.out.println(
                    "Invalid Contact.");

            return;

        }

        if (next != null) {

            next.handle(contact, tag);

        }

    }

}
