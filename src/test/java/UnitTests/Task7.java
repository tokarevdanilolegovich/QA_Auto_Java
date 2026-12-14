package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task7 {
    public int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative numbers not allowed");
        return (n == 0) ? 1 : n * factorial(n - 1);
    }

    @ParameterizedTest
    @CsvSource(value = {"1,1",
                        "5,120",
                         "7,5040",
                            "0,1"})
    void testNormal(int input,int expResult){
        assertEquals(expResult,factorial(input));
    }
    @Test
    void testNegative(){
        assertThrows(IllegalArgumentException.class,() -> factorial(-3));

    }
}
