package practice_11.practice_11_1;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class T5 {
    @Test
    void test(){
        String s = "abc";
        assertEquals(3,s.length());
        assertTrue(s.startsWith("a"));
    }
}
