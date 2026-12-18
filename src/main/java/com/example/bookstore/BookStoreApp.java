package com.example.bookstore;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

/** A small book store web server: /search?title=..., /welcome?name=..., /health. */
public final class BookStoreApp {

    private BookStoreApp() {
    }

    public static HttpServer start(int port) throws Exception {
        Store.createSampleData();
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/search", (exchange) -> answer(exchange, () -> String.join("\n", BookSearch.byTitle(query(exchange, "title")))));
        server.createContext("/welcome", (exchange) -> answer(exchange, () -> Greeting.welcome(query(exchange, "name"))));
        server.createContext("/health", (exchange) -> answer(exchange, () -> "ok"));
        server.start();
        return server;
    }

    private interface Body {
        String get() throws Exception;
    }

    private static void answer(HttpExchange exchange, Body body) throws IOException {
        byte[] text;
        int status = 200;
        try {
            text = body.get().getBytes(StandardCharsets.UTF_8);
        } catch (Exception e) {
            status = 500;
            text = "Something went wrong".getBytes(StandardCharsets.UTF_8);
        }
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        exchange.sendResponseHeaders(status, text.length);
        try (var out = exchange.getResponseBody()) {
            out.write(text);
        }
    }

    private static String query(HttpExchange exchange, String name) {
        String raw = exchange.getRequestURI().getRawQuery();
        if (raw == null) {
            return "";
        }
        for (String pair : raw.split("&")) {
            String[] parts = pair.split("=", 2);
            if (parts[0].equals(name) && parts.length == 2) {
                return URLDecoder.decode(parts[1], StandardCharsets.UTF_8);
            }
        }
        return "";
    }

    public static void main(String[] args) throws Exception {
        start(8080);
        System.out.println("Book store on http://localhost:8080/search?title=Gitanjali");
    }
}
