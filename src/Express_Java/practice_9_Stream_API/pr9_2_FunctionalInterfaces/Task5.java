package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.BiFunction;

public class Task5 {
    public static void main(String[] args){
        BiFunction<String,String,String> f = (a,b) -> {
            System.out.print("f ");
            return a + b;
        };

        String r = f.apply("A", "B") + f.apply("C","D");//"AB" + "CD" = "ABCD"
        System.out.println();
        System.out.println(r);
    }
}
