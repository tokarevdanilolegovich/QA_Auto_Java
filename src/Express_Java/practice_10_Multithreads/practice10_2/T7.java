package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class T7 {
    public static void main(String[] args){
        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(() -> System.out.println("A"));
        executor.submit(() -> System.out.println("B"));
        executor.submit(() -> System.out.println("C"));

        executor.shutdown();
    }
}
