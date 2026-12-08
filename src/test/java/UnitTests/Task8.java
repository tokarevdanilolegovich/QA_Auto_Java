package UnitTests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Task8 {
    public int findSecondMax(int[] numbers) {
        return Arrays.stream(numbers).distinct().sorted().skip(numbers.length - 2).findFirst().orElseThrow();
    }

    static Stream<Arguments> arrayProvide(){
        return Stream.of(
                Arguments.of(new int[]{3,5,7,2},5),
                Arguments.of(new int[]{10,20,30,40},30)
        );
    }

    @ParameterizedTest
    @MethodSource("arrayProvide")
    void testStandardArray(int[] numbers,int expectedSecondMax){
        assertEquals(expectedSecondMax,findSecondMax(numbers));
    }

    @Test
    void testEqualArray(){
        int[] a = {4,4,4,4};
        assertThrows(NoSuchElementException.class,() -> findSecondMax(a));
    }

    @Test
    void testOneElementArray(){
        int[] a = {8};
        // Нет второго по величине -> контракт метода: NoSuchElementException
        // (сейчас красный: заготовка падает на skip(-1) с IllegalArgumentException)
        assertThrows(NoSuchElementException.class,() -> findSecondMax(a));
    }

    @Test
    void testEmptyArray(){
        int[] a = {};
        // (сейчас красный: заготовка падает на skip(-2) с IllegalArgumentException)
        assertThrows(NoSuchElementException.class,() -> findSecondMax(a));

    }

    @Test
    void testDuplicateOfMaximum(){
        // Дубликат максимума не должен становиться "вторым максимумом"
        // (сейчас красный: заготовка skip(length-2) возвращает 7 вместо 5)
        int[] a = {7,7,5};
        assertEquals(5,findSecondMax(a));
    }

    @Test
    void testNullArray(){
        // Arrays.stream(null) -> NullPointerException
        assertThrows(NullPointerException.class,() -> findSecondMax(null));
    }
}
