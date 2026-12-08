package practice_11.practice_11_1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class T2 {
    static int div(int a,int b){
        return a/b;
    }
    @Test
    void test(){

        assertThrows(ArithmeticException.class,() -> div(1,0));
        //int x = div(1,0);
        //assertThrows(ArithmeticException.class,() -> x; - неправильный вариант
    }
}
