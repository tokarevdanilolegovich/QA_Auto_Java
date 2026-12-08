package practice_11.practice_11_1;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class T5_1 {
    @Test
    void test(){
        String s = "abcd";
        assertAll(
        () -> assertEquals(3,s.length()), //false
        () -> assertTrue(s.startsWith("a"))//true
        );

    }
}
