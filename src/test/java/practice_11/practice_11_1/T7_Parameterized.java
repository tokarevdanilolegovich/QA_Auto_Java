package practice_11.practice_11_1;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.*;

public class T7_Parameterized {
    static int max(int a,int b){
        return a > b ? a : b; //Если a больше b, метод вернёт a; в противном случае — b
        // (если числа равны, вернётся b
    }

    @ParameterizedTest
    @CsvSource({
            "5, 1, 5",
            "3, 7, 7",
            "9, 9, 9"
    })
    void maxTest(int a,int b,int expected){
        assertEquals(expected, max(a,b));
    }



}
//MethodSource - исполнение кода для подготовки парметров
//ValueSource - только для 1 параметра с фиксированным значением
//CsvSource - фиксированные значения с несколькими параметрами
//
