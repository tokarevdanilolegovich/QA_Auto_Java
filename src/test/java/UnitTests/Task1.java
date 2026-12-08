package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task1 {
    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 4, -4})
    void mustReturnTrueForEven(int number){
        assertTrue(isEven(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1,-3})
    void mustReturnFalseForNotEven(int number){
        assertFalse(isEven(number));
    }

}
