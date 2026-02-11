package com.company.ems.util;

public class DatabaseConnection {

    private static boolean connected = false;

    private DatabaseConnection() {}

    public static void connect() {
        if (!connected) {
            System.out.println("Connecting to database...");
            connected = true;
            System.out.println("Database connected successfully.");
        }
    }
}

