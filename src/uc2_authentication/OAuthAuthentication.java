package uc2_authentication;

public class OAuthAuthentication implements Authentication {

    @Override
    public boolean login(String email, String password) {

        System.out.println("OAuth Authentication is not implemented.");

        return false;
    }

}