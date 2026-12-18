package com.example.bookstore;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/** The shopping cart travels between visits as bytes. */
public final class Cart {

    private Cart() {
    }

    public static byte[] save(ArrayList<String> titles) throws IOException {
        var bytes = new ByteArrayOutputStream();
        try (var out = new ObjectOutputStream(bytes)) {
            out.writeObject(titles);
        }
        return bytes.toByteArray();
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<String> load(byte[] saved) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(saved))) {
            return (ArrayList<String>) in.readObject();
        }
    }
}
