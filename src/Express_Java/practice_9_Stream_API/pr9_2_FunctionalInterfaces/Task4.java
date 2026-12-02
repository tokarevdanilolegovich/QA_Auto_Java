package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.Supplier;

public class Task4 {
    private static int counter = 0;
    public static void main(String[] args){
        Supplier<Integer> s = () -> ++counter;

        System.out.println(s.get());
        System.out.println(s.get());
        System.out.println(s.get());
    }
}
