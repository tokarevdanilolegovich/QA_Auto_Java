package practice_11.practice_11_1;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class T4 {
    @Test
    void test(){
        int[]a = {1,2};//a = Object@1821
        int[]b = {1,2};//b = Object@1822
        assertEquals(a,b);//Здесь сравниваются ссылки на объекты, ссылки здесь разные: a==b => false
        //два разных массива,две разных ссылки в памяти
        assertArrayEquals(a,b);//этот метод уже будет сравнивать массивы корректно
    }

}
