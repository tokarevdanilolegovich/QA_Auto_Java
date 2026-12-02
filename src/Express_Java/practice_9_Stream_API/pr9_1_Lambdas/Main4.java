package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;
import java.util.concurrent.Callable;

public class Main4 {
    static void run(Runnable r){
        r.run();
    }
    static void run(Callable<Integer> c) throws Exception {
        System.out.println(c.call());
    }

    public static void main(String[] args) throws Exception{
        run(() -> System.out.println("R"));
        run(() -> 42);
    }
}
