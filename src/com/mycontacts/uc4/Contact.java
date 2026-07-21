package com.mycontacts.uc4;

import com.mycontacts.uc6.contactMemento;

public abstract class Contact {

    private String name;
    private String phoneNumber;
    private String email;

    public Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }
    public contactMemento save() {
        return new contactMemento(name, phoneNumber, email);
    }

    public void restore(contactMemento memento) {
        this.name = memento.getName();
        this.phoneNumber = memento.getPhone();
        this.email = memento.getEmail();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phone) {
        this.phoneNumber = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {

        return "Name : " + name +
                "\nPhone : " + phoneNumber +
                "\nEmail : " + email;
    }

}