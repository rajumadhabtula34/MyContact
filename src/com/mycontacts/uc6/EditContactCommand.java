package com.mycontacts.uc6;

import com.mycontacts.uc4.Contact;

public class EditContactCommand implements EditCommand {

    private Contact contact;

    private String newName;
    private String newPhone;
    private String newEmail;

    private contactMemento backup;

    public EditContactCommand(Contact contact,
                              String newName,
                              String newPhone,
                              String newEmail) {

        this.contact = contact;

        this.newName = newName;
        this.newPhone = newPhone;
        this.newEmail = newEmail;
    }

    @Override
    public void execute() {

        backup = contact.save();

        contact.setName(newName);
        contact.setPhoneNumber(newPhone);
        contact.setEmail(newEmail);

        System.out.println("Contact Updated.");

    }

    @Override
    public void undo() {

        contact.restore(backup);

        System.out.println("Undo Successful.");

    }

}
