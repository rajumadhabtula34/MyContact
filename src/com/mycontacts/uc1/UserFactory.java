package com.mycontacts.uc1;

public class UserFactory {

    public static User createUser(String type,
                                  String name,
                                  String email,
                                  String password) {

        if (type.equalsIgnoreCase("Premium")) {
            return new PremiumUser(name, email, password);
        }

        return new FreeUser(name, email, password);
    }
}