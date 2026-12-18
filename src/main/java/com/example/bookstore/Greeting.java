package com.example.bookstore;

import java.util.Map;

import org.apache.commons.text.StringSubstitutor;

/** Fills in the welcome message shown on the home page. */
public final class Greeting {

    private Greeting() {
    }

    public static String welcome(String name) {
        return new StringSubstitutor(Map.of("name", name)).replace("Welcome to the book store, ${name}!");
    }
}
