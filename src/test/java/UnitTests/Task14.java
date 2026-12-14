package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task14 {
    public double findAverage(int[] numbers) {
        return Arrays.stream(numbers).average().orElseThrow();
    }

    @Test
    void testStandardArray(){
        int[] numbers = {1,2,3,4,5};
        assertEquals(3.0,findAverage(numbers),1e-9);
    }
    @Test
    void testOneElementArray(){
        int[] numbers = {10};
        assertEquals(10.0,findAverage(numbers),1e-9);
    }
    @Test
    void testEmptyArray(){
        int[] numbers = {};
        assertThrows(NoSuchElementException.class,() -> findAverage(numbers));
    }

    @Test
    void testDoubleAverage(){
        int[]numbers ={1,2,3,4};
        assertEquals(2.5,findAverage(numbers),1e-9);
    }

}
