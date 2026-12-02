package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.IntUnaryOperator;

public class Task8 {
    public static void main(String[] args){
        int base = 10;
        IntUnaryOperator op = x -> x + base;

        System.out.println(op.applyAsInt(5));
        //base = 20; переменная в лямбде должна быть final или effective final
    }
}
