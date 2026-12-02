package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;
import java.util.function.BiFunction;

public class Main9 {
    public static void main(String[] args){
        BiFunction<Integer,Integer,Integer> f = (var a, var b) -> a + b;
        System.out.println(f.apply(2,3));
    }
}
