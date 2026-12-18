package com.example.bookstore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Runs the real store, so a fix that breaks search, the cart, settings or the invoice fails here. */
class BookStoreTest {

    private static HttpServer server;

    @BeforeAll
    static void start() throws Exception {
        server = BookStoreApp.start(0);
    }

    @AfterAll
    static void stop() {
        server.stop(0);
    }

    private static String get(String path) throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://localhost:" + server.getAddress().getPort() + path)).build();
        return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString()).body();
    }

    @Test
    void findsBookByTitle() throws Exception {
        assertEquals("Gitanjali by Rabindranath Tagore, Rs 250.00", get("/search?title=Gitanjali"));
    }

    @Test
    void unknownTitleFindsNothing() throws Exception {
        assertEquals(List.of(), BookSearch.byTitle("No such book"));
    }

    @Test
    void welcomesByName() throws Exception {
        assertEquals("Welcome to the book store, Asha!", get("/welcome?name=Asha"));
    }

    @Test
    void healthAnswers() throws Exception {
        assertEquals("ok", get("/health"));
    }

    @Test
    void passwordFingerprintIsStable() throws Exception {
        String once = Customers.passwordFingerprint("secret-for-test");
        assertEquals(once, Customers.passwordFingerprint("secret-for-test"));
        assertFalse(once.contains("secret"));
    }

    @Test
    void cartComesBackTheSame() throws Exception {
        var titles = new ArrayList<>(List.of("Gitanjali", "Malgudi Days"));
        assertEquals(titles, Cart.load(Cart.save(titles)));
    }

    @Test
    void readsYamlSettings() {
        assertEquals("Ahmedabad", Settings.read("city: Ahmedabad\nopen: true").get("city"));
    }

    @Test
    void invoiceIsPdf() throws Exception {
        byte[] pdf = Invoice.forBook("Wings of Fire, Rs 399.00");
        assertTrue(new String(pdf, 0, 5, StandardCharsets.ISO_8859_1).startsWith("%PDF-"));
    }

    @Test
    void paymentEndpointIsSet() {
        assertTrue(PaymentSettings.endpoint().startsWith("https://"));
    }
}
