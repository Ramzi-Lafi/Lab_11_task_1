package com.test;

import org.junit.jupiter.api.Test;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.*;

public class EmailValidationTest {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "[a-zA-Z0-9.+_-]+" +
                    "@" +
                    "([a-zA-Z0-9]([a-zA-Z0-9-]*[a-zA-Z0-9])?\\.)" +
                    "+" +
                    "[a-zA-Z]{2,}"
    );

    private boolean isValidEmail(String email) {
        Matcher matcher = EMAIL_PATTERN.matcher(email);
        return matcher.matches();
    }

    @Test
    void testValidSimpleEmail() {
        assertTrue(isValidEmail("test@example.com"));
    }

    @Test
    void testValidSubdomainEmail() {
        assertTrue(isValidEmail("test@stu.vistula.edu.pl"));
    }

    @Test
    void testInvalidMissingDot() {
        assertFalse(isValidEmail("test@examplecom"));
    }

    @Test
    void testInvalidConsecutiveDots() {
        assertFalse(isValidEmail("test@vistula..pl"));
    }
}