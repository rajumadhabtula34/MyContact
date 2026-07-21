package com.mycontacts.uc12;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc11.Tag;

public class ContactTagService {

    private Handler chain;

    public ContactTagService() {

        Handler contactValidation =
                new ContactValidationHandler();

        Handler tagValidation =
                new TagValidationHandler();

        Handler applyTag =
                new ApplyTagHandler();

        contactValidation.setNext(tagValidation);

        tagValidation.setNext(applyTag);

        chain = contactValidation;

    }

    public void applyTag(Contact contact,
                         Tag tag) {

        chain.handle(contact, tag);

    }

}
