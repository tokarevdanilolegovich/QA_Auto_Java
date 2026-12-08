package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task18 {
    public int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    @Test
    void testStandardNumbers(){
        assertEquals(12,gcd(24,36));
    }

    @Test
    void testSimpleNumbers(){
        assertEquals(1,gcd(101,103));
    }

    @Test
    void testZero(){
        assertEquals(10,gcd(0,10));
    }
}
