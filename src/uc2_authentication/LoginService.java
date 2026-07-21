package uc2_authentication;

public class LoginService {

    private Authentication authentication;

    public LoginService(Authentication authentication) {
        this.authentication = authentication;
    }

    public void login(String email, String password) {

        if (authentication.login(email, password)) {

            System.out.println("Login Successful");

            System.out.println("Welcome "
                    + SessionManager.getInstance()
                            .getCurrentUser()
                            .getName());

        } else {

            System.out.println("Invalid Email or Password");

        }

    }

}
