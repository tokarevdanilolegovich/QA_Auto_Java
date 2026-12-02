package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.Consumer;

public class Task2 {
    public static void main(String[] args){
        Consumer<String> c1 = s -> System.out.print("[" + s + "]");
        Consumer<String> c2 = s ->System.out.print("(" + s.length() + ")");

        c1.andThen(c2).accept("Java");
    }
}
