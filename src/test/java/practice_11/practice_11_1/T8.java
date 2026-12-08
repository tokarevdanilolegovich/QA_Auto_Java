package practice_11.practice_11_1;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
public class T8 {
    static List<Integer> top2(List<Integer>xs){
        return xs.stream()
                .sorted()
                .limit(2)
                .toList();
    }

    @Test
    void test(){
        var result = top2(List.of(5,1,3));
        assertTrue(result.size() == 2);
    }
}
