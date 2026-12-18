package com.example.bookstore;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Finds books by title. */
public final class BookSearch {

    private static final Logger log = LogManager.getLogger(BookSearch.class);

    private BookSearch() {
    }

    public static List<String> byTitle(String title) throws SQLException {
        log.info("Book search: {}", title);
        List<String> found = new ArrayList<>();
        String sql = "select title, author, price from book where title = '" + title + "'";
        try (Connection connection = Store.connect();
             Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(sql)) {
            while (rows.next()) {
                found.add(rows.getString("title") + " by " + rows.getString("author") + ", Rs " + rows.getBigDecimal("price"));
            }
        }
        return found;
    }
}
