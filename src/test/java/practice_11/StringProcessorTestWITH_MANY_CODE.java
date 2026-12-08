package practice_11;

import Express_Java.practice_11.StringProcessor;
import org.junit.jupiter.api.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class StringProcessorTestWITH_MANY_CODE {
    /*Тесты для переворота строки:
    happy path: "sasha" -> "ahsas"
    corner case: "" -> ""
                 "a" -> "a"
                 null -> IllegalArgumentException

     */
    @Test
    public void userCanReverseValidString() {
        StringProcessor stringProcessor = new StringProcessor();
        String initialString = "sasha";
        String expectedString = "ahsas1";
        String reversedString = stringProcessor.reverse(initialString);

        assertEquals(expectedString,reversedString,
                "String reversed incorrectly!");
    }

    @Test
    public void userCanReverseValidStringForCornerCase() {
        StringProcessor stringProcessor = new StringProcessor();
        String initialString = "";
        String expectedString = "";
        String reversedString = stringProcessor.reverse(initialString);

        assertEquals(expectedString,reversedString,
                "String reversed incorrectly!");
    }

    @Test
    public void userCanReverseValidStringForCornerCaseWithOneLetter() {
        StringProcessor stringProcessor = new StringProcessor();
        String initialString = "A";
        String expectedString = "A";
        String reversedString = stringProcessor.reverse(initialString);

        assertEquals(expectedString,reversedString,
                "String reversed incorrectly!");
    }
}
