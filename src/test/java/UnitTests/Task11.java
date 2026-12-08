package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task11 {
    public List<Integer> filterEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
    }

    @Test
    void testStandardList(){
        List<Integer> rawList = new LinkedList<>(List.of(1,2,3,4,5,6));
        List<Integer> expectedList = new LinkedList<>(List.of(2,4,6));
        assertEquals(expectedList,filterEvenNumbers(rawList));
    }
    @Test
    void testListWithoutEvens(){
        List<Integer> rawList = new LinkedList<>(List.of(1,3,5,7,9,155));
        List<Integer> expectedList = new LinkedList<>();
        assertEquals(expectedList,filterEvenNumbers(rawList));
    }
    @Test
    void testEmptyList(){
        List<Integer> rawList = new LinkedList<>(List.of());
        List<Integer> expectedList = new LinkedList<>();
        assertEquals(expectedList,filterEvenNumbers(rawList));
    }
}
