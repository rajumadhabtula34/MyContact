package com.mycontacts.uc12;

import com.mycontacts.uc4.Contact;
import com.mycontacts.uc11.Tag;

public abstract class Handler {

    protected Handler next;

    public void setNext(Handler next) {

        this.next = next;

    }

    public abstract void handle(Contact contact,
                                Tag tag);

}
