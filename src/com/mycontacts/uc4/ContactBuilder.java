package com.mycontacts.uc4;

public class ContactBuilder {

    private String name;
    private String phone;
    private String email;

    public ContactBuilder setName(String name) {

        this.name = name;
        return this;

    }

    public ContactBuilder setPhone(String phone) {

        this.phone = phone;
        return this;

    }

    public ContactBuilder setEmail(String email) {

        this.email = email;
        return this;

    }

    public Contact build(int choice) {

        return ContactFactory.createContact(
                choice,
                name,
                phone,
                email);

    }

}