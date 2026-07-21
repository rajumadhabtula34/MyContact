package uc3_profile;

import com.mycontacts.uc1.*;

public class UpdateProfileCommand implements ProfileCommand {

    private User user;
    private String newName;
    private String newEmail;

    public UpdateProfileCommand(User user, String newName, String newEmail) {
        this.user = user;
        this.newName = newName;
        this.newEmail = newEmail;
    }

    @Override
    public void execute() {
        user.setName(newName);
        user.setEmail(newEmail);

        System.out.println("Profile Updated Successfully.");
    }
}