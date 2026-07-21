package uc3_profile;

import com.mycontacts.uc1.*;

public class ProfileService {

    public void viewProfile(User user) {

        System.out.println("------ Profile ------");
        System.out.println("Name  : " + user.getName());
        System.out.println("Email : " + user.getEmail());
        System.out.println("Type  : " + user.getClass().getSimpleName());
    }

    public void updateProfile(ProfileCommand command) {
        command.execute();
    }
}