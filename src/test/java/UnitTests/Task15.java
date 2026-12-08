package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task15 {
    public List<Integer> mapToLengths(List<String> words) {
        return words.stream().map(String::length).collect(Collectors.toList());
    }
    @Test
    void testStandardList(){
        List<String> rawStringList = new LinkedList<>(List.of("Java", "C++", "Go"));
        List<Integer> expectedList = new LinkedList<>(List.of(4,3,2));
        assertEquals(expectedList, mapToLengths(rawStringList));
    }

    @Test
    void testEmptyList(){
        List<String> rawStringList = new LinkedList<>();
        List<Integer> expectedList = new LinkedList<>();
        assertEquals(expectedList,mapToLengths(rawStringList));
    }
}
