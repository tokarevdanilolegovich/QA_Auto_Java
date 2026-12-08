package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.lang.reflect.Array;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task4 {
    public int findMax(int[] numbers) {
        return Arrays.stream(numbers).max().orElseThrow();
    }

    @Test
    void testPositiveArray(){
        int[] numbers = {3, 5, 7, 2};
        assertEquals(7,findMax(numbers));
    }

    @Test
    void testNegativeArray(){
        assertEquals(-2,findMax(new int[] {-3, -5, -7, -2}));
    }

    @Test
    void testOneNumber(){
        int[] oneNumber = {1};
        assertEquals(1,findMax(oneNumber));
    }
    @Test
    void testEmptyArray(){
        int[] emptyArray = {};
        assertThrows(NoSuchElementException.class , () -> findMax(emptyArray));
    }

    @Test
    void testNull(){
        assertThrows(NullPointerException.class,() -> findMax(null));
    }

}
