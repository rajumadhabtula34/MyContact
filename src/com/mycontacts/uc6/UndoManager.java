package com.mycontacts.uc6;

public class UndoManager {

    private EditCommand command;

    public void execute(EditCommand command) {

        this.command = command;

        command.execute();

    }

    public void undo() {

        if (command != null) {

            command.undo();

        }

    }

}