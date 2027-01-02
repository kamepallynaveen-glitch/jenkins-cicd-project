
package com.example;

public class App {

    public static String getMessage() {
        return "Application is running successfully!";
    }

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("Welcome to Jenkins CI/CD Project");
        System.out.println("================================");

        System.out.println(getMessage());

        System.out.println("GitHub Webhook Test: Automatic Build Triggered!");
    }
}

