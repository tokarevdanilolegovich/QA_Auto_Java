package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task9 {
    public int countWords(String sentence) {
        return sentence.trim().isEmpty() ? 0 : sentence.split("\\s+").length;
    }

    @Test
    void testStandardString(){
        assertEquals(2,countWords("Hello world"));
    }

    @Test
    void testExtraSpaceString(){
        assertEquals(3,countWords(" Java is awesome "));
        //Тест не проходит - метод реализован некорректно
    }

    @Test
    void testEmptyString(){
        assertEquals(0,countWords(""));
    }
    @Test
    void testOnlySpace(){
        assertEquals(0,countWords(" "));
    }
    @Test
    void testNull(){
        assertThrows(IllegalArgumentException.class,() -> countWords(null));
    }
}
