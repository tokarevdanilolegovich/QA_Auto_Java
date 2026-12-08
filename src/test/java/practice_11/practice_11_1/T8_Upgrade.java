package practice_11.practice_11_1;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;



//сортировка + вывод 2ух элементов
public class T8_Upgrade {
    static List<Integer> top2(List<Integer> xs) {
        return xs.stream()
                .sorted()
                .limit(2)
                .toList();
    }
}

//    @ParameterizedTest
//    @ValueSource([5,1,3])
//    void test(int[] array){
//        assertTrue(array.toList().size() == 2);
//    }
//}