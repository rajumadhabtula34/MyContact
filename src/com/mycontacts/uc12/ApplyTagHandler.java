package com.mycontacts.uc12;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc11.Tag;

public class ApplyTagHandler extends Handler {

    @Override
    public void handle(Contact contact,
                       Tag tag) {

        contact.addTag(tag);

        System.out.println(
                "Tag Applied Successfully.");

    }

}