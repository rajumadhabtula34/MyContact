package com.mycontacts.uc7;

import com.mycontacts.uc4.Contact;

public class NotificationObserver implements ContactObserver {

    @Override
    public void update(Contact contact) {

        System.out.println(
                "Notification : "
                        + contact.getName()
                        + " deleted successfully.");

    }

}