package com.mycontacts.uc9;

import com.mycontacts.uc4.Contact;

public class NameSpecification implements Specification {

    private String keyword;

    public NameSpecification(String keyword) {
        this.keyword = keyword;
    }

    @Override
    public boolean isSatisfied(Contact contact) {

        return contact.getName()
                .toLowerCase()
                .contains(keyword.toLowerCase());

    }

}
