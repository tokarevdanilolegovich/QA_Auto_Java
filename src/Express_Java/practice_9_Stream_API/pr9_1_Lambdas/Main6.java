package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;
import java.util.function.Supplier;

public class Main6 {
    public static void main(String[] args){
        Supplier<Integer> s = () -> {
            if (System.currentTimeMillis()>0) throw new RuntimeException("x");
            return 1;
        };
        System.out.println(s.get());
    }
}
