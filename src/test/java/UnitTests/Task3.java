package UnitTests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task3 {
    public String reverse(String input) {
        if (input == null) return null;
        return new StringBuilder(input).reverse().toString();
    }
    @ParameterizedTest
    @CsvSource(value = {"hello,olleh",
                "Java,avaJ",
                "'',''",
                "a,a",
                "null,null",
                "12345,54321"},nullValues = "null"
    )
    void mustReverseString(String input,String expectedString){
        assertEquals(expectedString,reverse(input));
    }

}
