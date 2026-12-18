package com.example.bookstore;

import java.io.IOException;

/** Copies the uploaded cover images to the backup folder. */
public final class Backup {

    private Backup() {
    }

    public static Process covers(String folder) throws IOException {
        return Runtime.getRuntime().exec("tar -czf backup/covers.tgz " + folder);
    }
}
