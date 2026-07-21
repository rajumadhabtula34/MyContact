package com.mycontacts.uc4;

import java.util.ArrayList;
import java.util.List;

import com.mycontacts.uc11.Tag;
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

    private List<Tag> tags = new ArrayList<>();

    public void addTag(Tag tag) {
        tags.add(tag);
    }

    public List<Tag> getTags() {
        return tags;
    }
    @Override
    public String toString() {

        return "Name : " + name +
                "\nPhone : " + phoneNumber +
                "\nEmail : " + email;
    }

}