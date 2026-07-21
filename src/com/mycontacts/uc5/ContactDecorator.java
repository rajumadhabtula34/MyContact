package com.mycontacts.uc5;

public abstract class ContactDecorator implements ContactDisplay {

    protected ContactDisplay display;

    public ContactDecorator(ContactDisplay display) {
        this.display = display;
    }

}