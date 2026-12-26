package com.example.devops;

public class App {

    public static String greet(String name) {
        return "Hello, " + name + "! Built with Maven.";
    }

    public static void main(String[] args) {
        System.out.println(greet("DevOps"));
    }
}
