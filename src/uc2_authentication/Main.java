package uc2_authentication;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.mycontacts.uc1.*;

public class Main {

    public static void main(String[] args) {

        List<User> users = new ArrayList<>();

        users.add(
                new FreeUser(
                        "Ram",
                        "ram@gmail.com",
                        PasswordUtil.hashPassword("1234")
                )
        );

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email : ");
        String email = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        Authentication auth = new BasicAuthentication(users);

        LoginService service = new LoginService(auth);

        service.login(email, password);

        sc.close();
    }
}