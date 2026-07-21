package com.mycontacts.uc12;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc11.Tag;

public class TagValidationHandler extends Handler {

    @Override
    public void handle(Contact contact,
                       Tag tag) {

        if (tag == null) {

            System.out.println(
                    "Invalid Tag.");

            return;

        }

        if (next != null) {

            next.handle(contact, tag);

        }

    }

}
