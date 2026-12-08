package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task2 {
    public int countVowels(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        return (int) input.toLowerCase().chars()
                .filter(c -> "aeiou".indexOf(c) != -1)
                .count();
    }

    @ParameterizedTest
    @CsvSource({"hello,2",
                "java,2",
                "AEIOU,5",
                "'' ,0",
                "bcdfg,0"})
    void mustCorrectlyCountVowels(String word,int expectedVowels){
        assertEquals(expectedVowels,countVowels(word));

    }
    @Test
    void mustThrowException(){
        assertThrows(IllegalArgumentException.class,()->countVowels(null));

    }

}
