package practice_11.practice_11_1;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;



import java.util.*;

public class T7 {
    static int max(int a,int b){
        return a > b ? a : b; //Если a больше b, метод вернёт a; в противном случае — b
        // (если числа равны, вернётся b
    }

    @Test
    void t1(){
        assertEquals(5, max(5,1)); //true
    }
    @Test
    void t2(){
        assertEquals(7, max(3,7));//true
    }
    @Test
    void t3(){
        assertEquals(9, max(9,9));//true
    }

}
