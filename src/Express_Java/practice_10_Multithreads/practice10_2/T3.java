package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class T3 {
    public static void main(String[] args){
        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.submit(()->{
            System.out.println("Task");
        });

        System.out.println("Main");

        executor.shutdown();
    }
}
