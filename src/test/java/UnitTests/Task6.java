package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task6 {

    public boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");
    }

    @ParameterizedTest
    @ValueSource(strings = { "test@example.com", "user.name@domain.co", "a@b.cc" })
    void testValidEmail(String input){
        assertTrue(isValidEmail(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"bad@.com", "no-at-symbol", "@missing-user.com", "user@domain" })
    void testInvalidEmail(String input){
        assertFalse(isValidEmail(input));
    }
    @Test
    void testEmptyString(){
        assertFalse(isValidEmail(""));
    }
    @Test
    void testNull(){
        assertFalse(isValidEmail(null));
    }
}
