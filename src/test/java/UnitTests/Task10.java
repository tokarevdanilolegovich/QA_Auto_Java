package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class Task10 {
    public boolean isValidPhoneNumber(String phone) {
        return phone.matches("\\+\\d{1,3} \\d{10}");
    }

    @ParameterizedTest
    @ValueSource(strings ={"+1 1234567890","+44 9876543210","+999 1111111111"})
    void testValidNumbers(String number){
        assertTrue(isValidPhoneNumber(number));
    }
    @ParameterizedTest
    @ValueSource(strings ={"12345","invalid","+1 abcdefghij","+1234 1234567890","+1 123",""})
    void testInvalidNumbers(String number){
        assertFalse(isValidPhoneNumber(number));
    }
    @Test
    void testNullNumber(){
        assertThrows(IllegalArgumentException.class,() -> isValidPhoneNumber(null));
    }
}
