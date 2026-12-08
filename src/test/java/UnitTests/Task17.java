package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task17 {
    public boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) return false;
        return password.matches("^(?=.*[A-Z])(?=.*\\d).+$");
    }

    @Test
    void testValidPassword(){
        assertTrue(isValidPassword("Password1"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"pass","password"})
    void testInvalidPassword(String password){
        assertFalse(isValidPassword(password));
    }

    @Test
    void testNullPassword(){
        assertFalse(isValidPassword(null));
    }
}
