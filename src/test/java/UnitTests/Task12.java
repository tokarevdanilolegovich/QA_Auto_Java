package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.stream.Collectors;

public class Task12 {
    public List<String> sortByLength(List<String> words) {
        return words.stream()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());
    }

    @Test
    void testStandardList(){
        List<String> rawList = new LinkedList<>(List.of("Java", "C", "Python"));
        List<String> expectedList = new LinkedList<>(List.of("C", "Java", "Python"));
        assertEquals(expectedList,sortByLength(rawList));
    }

    @Test
    void testEqualLengthStrings(){
        List<String> rawList = new LinkedList<>(List.of("aa", "bb", "cc"));
        List<String> expectedList = new LinkedList<>(List.of("aa", "bb", "cc"));
        assertEquals(expectedList,sortByLength(rawList));
    }
    @Test
    void testEmptyList(){
        List<String> rawList = new LinkedList<>();
        List<String> expectedList = new LinkedList<>();
        assertEquals(expectedList,sortByLength(rawList));
    }

}
