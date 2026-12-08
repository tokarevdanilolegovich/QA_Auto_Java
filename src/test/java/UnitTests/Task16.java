package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task16 {
    public String[] splitString(String input, String delimiter) {
        return input.split(delimiter);
    }
    @Test
    void testStandardString(){
        String rawString = "Java,Python,C++";
        String[] expectedArray = {"Java", "Python", "C++"};
        assertArrayEquals(expectedArray,splitString(rawString,","));
    }

    @Test
    void testEmptyString(){
        String[]expectedArray = {""};
        String rawString = "";
        assertArrayEquals(expectedArray,splitString(rawString,","));
    }
    @Test
    void testOneWordArray(){
        String[]expectedArray = {"word"};
        String rawString = "word";
        assertArrayEquals(expectedArray,splitString(rawString,","));
    }
}
