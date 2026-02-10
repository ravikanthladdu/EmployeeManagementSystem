package com.company.ems.service;

public class AuthService {

    public boolean validate(String username, String password) {
        return username.equals("ravikanth") && password.equals("ravi123");
    }
}
