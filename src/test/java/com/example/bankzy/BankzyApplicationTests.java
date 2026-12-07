package com.example.bankzy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BankzyApplicationTests {

    @Autowired
    private DataSource dataSource;

    @Test
    void contextLoadsAndConnectsToDatabase() throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            assertTrue(connection.isValid(5));
            String expected = System.getenv().getOrDefault("BANKZY_EXPECT_DB", "H2");
            assertEquals(expected, connection.getMetaData().getDatabaseProductName());
            String expectedName = System.getenv("BANKZY_EXPECT_DB_NAME");
            if (expectedName != null) {
                assertEquals(expectedName, connection.getCatalog());
            }
        }
    }

}
