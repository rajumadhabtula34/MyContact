package com.mycontacts.uc9;

import com.mycontacts.uc4.Contact;

public class PhoneSpecification implements Specification {

    private String phone;

    public PhoneSpecification(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean isSatisfied(Contact contact) {

        return contact.getPhoneNumber().contains(phone);

    }

}