package uc3_profile;

import java.util.Scanner;

import com.mycontacts.uc1.*;
import uc2_authentication.SessionManager;

public class Main {

    public static void main(String[] args) {

        User user = new FreeUser(
                "Ram",
                "ram@gmail.com",
                PasswordUtil.hashPassword("1234"));

        SessionManager.getInstance().login(user);

        ProfileService service = new ProfileService();

        Scanner sc = new Scanner(System.in);

        service.viewProfile(SessionManager.getInstance().getCurrentUser());

        System.out.print("Enter New Name : ");
        String name = sc.nextLine();

        System.out.print("Enter New Email : ");
        String email = sc.nextLine();

        ProfileCommand command =
                new UpdateProfileCommand(
                        SessionManager.getInstance().getCurrentUser(),
                        name,
                        email);

        service.updateProfile(command);

        System.out.println();

        service.viewProfile(SessionManager.getInstance().getCurrentUser());

        sc.close();
    }
}
