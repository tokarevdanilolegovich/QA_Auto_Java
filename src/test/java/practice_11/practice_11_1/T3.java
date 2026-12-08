package practice_11.practice_11_1;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class T3 {
    @Test
    void test(){
        double x = 0.1 + 0.2; //0.30000000000000004
        //assertEquals(0.3,x);
        //Expected :0.3
        //Actual   :0.30000000000000004
        assertEquals(0.3,x,1e-9);

    }
}
//Чтобы сравнивать вещественные числа,нужно указывать дельту
