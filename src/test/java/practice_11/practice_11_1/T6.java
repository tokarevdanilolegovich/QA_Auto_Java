package practice_11.practice_11_1;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;

import java.util.*;

public class T6 {
    List<Integer> xs;

    @BeforeEach
    void setup(){
        List<Integer> xs = new ArrayList<>();

    }


    @Test
    void t1(){
        //List<Integer> xs = new ArrayList<>();
        xs.add(1);
        assertEquals(1,xs.size());
    }

    @Test
    void t2(){
        //List<Integer> xs = new ArrayList<>();
        xs.add(1);
        xs.add(2);
        assertEquals(2,xs.size());
    }
}
