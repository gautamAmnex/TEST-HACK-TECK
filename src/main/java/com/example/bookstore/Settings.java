package com.example.bookstore;

import java.util.Map;

import org.yaml.snakeyaml.Yaml;

/** Reads the store settings written in YAML. */
public final class Settings {

    private Settings() {
    }

    public static Map<String, Object> read(String text) {
        Yaml yaml = new Yaml();
        return yaml.load(text);
    }
}
