package com.company.ems.service;

public class LoginService {

    private AuthService authService = new AuthService();

    public boolean login(String user, String pass) {
        return authService.validate(user, pass);
    }
}
