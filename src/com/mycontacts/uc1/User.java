package com.mycontacts.uc1;

public abstract class User {

    private String name;
    private String email;
    private String password;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        return "Name : " + name +
                "\nEmail : " + email;
    }

	public void setName(String newName) {
		// TODO Auto-generated method stub
		this.name=newName;
		
	}

	public void setEmail(String newEmail) {
		// TODO Auto-generated method stub
		this.email=newEmail;
	}
}
