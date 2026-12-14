package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task20 {
    public boolean hasDuplicates(int[] numbers) {
        return Arrays.stream(numbers).distinct().count() != numbers.length;
    }

    @Test
    void testArrayWithoutDuplicates(){
        int[] numbers = {1,2,3,4,5};
        assertFalse(hasDuplicates(numbers));
    }

    @Test
    void testArrayWithDuplicates(){
        int[] numbers = {1,2,2,3};
        assertTrue(hasDuplicates(numbers));
    }

    @Test
    void testEmptyArray(){
        int[] numbers = {};
        assertFalse(hasDuplicates(numbers));
    }
    @Test
    void testOneElementArray(){
        int[] numbers = {1};
        assertFalse(hasDuplicates(numbers));
    }
    @Test
    void testOnlyDuplicatesArray(){
        int[] numbers = {11,11,11,11,11,11};
        assertTrue(hasDuplicates(numbers));
    }
}
