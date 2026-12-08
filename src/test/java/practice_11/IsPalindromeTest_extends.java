package practice_11;

import Express_Java.practice_11.StringProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class IsPalindromeTest_extends extends StringProcessorTest {


    /**
     * Тесты для проверки является ли полиндромом
     * Позитивные:
     * -Четное кол-во: "abba" -> true
     * -Нечетное кол-во: "hah" -> true
     *
     * Негативные:
     * -"john" -> false
     *
     * corner cases:
     * - "a" -> true
     * - "" -> true
     * - null -> IllegalArgumentException
     */

    @ParameterizedTest
    @ValueSource(strings = {
            // позитивные кейсы
            "abba","hah",
            //corner cases
            "a",""})
    public void userCanCheckIfValidStringIsPalindrome(String initialString){
        //StringProcessor stringProcessor = new StringProcessor();

        boolean actualResult = stringProcessor.isPalindrome(initialString);
        assertTrue(actualResult);

    }
    @Test
    public void userCanCheckIfStringIsNotPalindrome(){
        //StringProcessor stringProcessor = new StringProcessor();

        String initialString = "john";

        boolean actualResult = stringProcessor.isPalindrome(initialString);

        assertFalse(actualResult);
    }

    @Test
    public void userCannotCheckIfNullStringIsPalindrome(){
       assertThrows(IllegalArgumentException.class,() -> {
            stringProcessor.reverse(null);
        },"Checking if null string is palindrome lead to IllegalArgumentException");
    }

}
