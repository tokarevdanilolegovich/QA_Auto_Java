package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class T5 {
    public static void main(String[] args) throws Exception{
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {
            System.out.println("Task");
            return 100;
        });

        System.out.println("Main");

        System.out.println(future.get());

        executor.shutdown();
    }
}
/*
Программа началась с потока main
создался поток thread-1
в thread-1 отправилась задача исполнить код
в main отправилась задача распечатать main
 */