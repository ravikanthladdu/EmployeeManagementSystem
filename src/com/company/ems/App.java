package com.company.ems;

import com.company.ems.controller.MainMenu;
import com.company.ems.service.LoginService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginService();

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (loginService.login(user, pass)) {
            new MainMenu().showMenu();
        } else {
            System.out.println("Invalid credentials");
        }
    }
}
