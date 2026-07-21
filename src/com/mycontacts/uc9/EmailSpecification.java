package com.mycontacts.uc9;

import com.mycontacts.uc4.Contact;

public class EmailSpecification implements Specification {

    private String email;

    public EmailSpecification(String email) {
        this.email = email;
    }

    @Override
    public boolean isSatisfied(Contact contact) {

        return contact.getEmail()
                .toLowerCase()
                .contains(email.toLowerCase());

    }

}