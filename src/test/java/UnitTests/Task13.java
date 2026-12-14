package UnitTests;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Task13 {
    public boolean isAnagram(String str1, String str2) {
        if (str1 == null || str2 == null) return false;
        char[] arr1 = str1.toLowerCase().replaceAll("\\s", "").toCharArray();
        char[] arr2 = str2.toLowerCase().replaceAll("\\s", "").toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
    @Test
    void testAnagram(){
        assertTrue(isAnagram( "listen", "silent"));
    }
    @Test
    void testNotAnagram(){
        assertFalse(isAnagram("java", "python"));
    }
    @Test
    void testFirstNull(){
        assertFalse(isAnagram(null,"Golang"));
    }
    @Test
    void testSecondNull(){
        assertFalse(isAnagram("Go",null));
    }

    @Test
    void testLowerUpperCase(){
        assertTrue(isAnagram( "liSTen", "silenT"));
    }
    @Test
    void testExtraSpace(){
        assertTrue(isAnagram( "lis ten", "s ilent"));
    }
}
