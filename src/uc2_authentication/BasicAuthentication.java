package uc2_authentication;


import java.util.List;

import com.mycontacts.uc1.*;


public class BasicAuthentication implements Authentication {

    private List<User> users;

    public BasicAuthentication(List<User> users) {
        this.users = users;
    }

    @Override
    public boolean login(String email, String password) {

        String hashedPassword = PasswordUtil.hashPassword(password);

        for (User user : users) {

            if (user.getEmail().equals(email)
                    && user.getPassword().equals(hashedPassword)) {

                SessionManager.getInstance().login(user);

                return true;
            }
        }

        return false;
    }
}