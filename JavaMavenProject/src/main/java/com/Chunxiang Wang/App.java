package com.example;

import org.apache.commons.lang3.StringUtils;

/**
 * Simple Maven Application
 */
public class App {

    public static void main(String[] args) {
        String message = "hello world";

        System.out.println("Original: " + message);
        System.out.println("Capitalized: " + StringUtils.capitalize(message));
    }
}
