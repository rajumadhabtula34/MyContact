package com.mycontacts.uc1;

public class UserBuilder {

    private String name;
    private String email;
    private String password;

    public UserBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public UserBuilder setEmail(String email) {
        this.email = email;
        return this;
    }

    public UserBuilder setPassword(String password) {
        this.password = password;
        return this;
    }

    public User build(String type) {
        return UserFactory.createUser(type, name, email, password);
    }
}
