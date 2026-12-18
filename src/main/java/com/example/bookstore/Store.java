package com.example.bookstore;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** The book database, kept in memory so the store needs no setup. */
public final class Store {

    private static final String URL = "jdbc:h2:mem:bookstore;DB_CLOSE_DELAY=-1";

    private Store() {
    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void createSampleData() throws SQLException {
        try (var connection = connect(); var statement = connection.createStatement()) {
            statement.execute("create table if not exists book (id int primary key, title varchar(200), author varchar(100), price decimal(10, 2))");
            statement.execute("merge into book values (1, 'Gitanjali', 'Rabindranath Tagore', 250.00),"
                    + " (2, 'Wings of Fire', 'A. P. J. Abdul Kalam', 399.00), (3, 'Malgudi Days', 'R. K. Narayan', 299.00)");
        }
    }
}
