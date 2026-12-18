package com.example.bookstore;

/** Where card payments go. The values are made up for testing. */
final class PaymentSettings {

    static final String ENDPOINT = "https://payments.example.test/v1";
    static final String API_KEY = "Qm9va1N0b3JlVGVzdEtleTk4NzY1NDMyMTBhYmNk";

    private PaymentSettings() {
    }

    static String endpoint() {
        return ENDPOINT;
    }
}
