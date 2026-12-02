package Express_Java.Multithreading;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Task5 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService exService = Executors.newFixedThreadPool(4);


        Future<String> future1 = exService.submit(() ->{
            Thread.sleep(2000);
            return "Выполнение простого теста с задержкой - 1 прошло успешно";
        });
        Future<String> future2 = exService.submit(() ->{
            Thread.sleep(2000);
            return "Выполнение простого теста с задержкой - 2 прошло успешно";
        });
        Future<String> future3 = exService.submit(() ->{
            Thread.sleep(2000);
            return "Выполнение простого теста с задержкой - 3 прошло успешно";
        });
        Future<String> future4 = exService.submit(() ->{
            Thread.sleep(2000);
            return "Выполнение простого теста с задержкой - 4 прошло успешно";
        });

        System.out.println(future1.get());
        System.out.println(future2.get());
        System.out.println(future3.get());
        System.out.println(future4.get());


        exService.shutdown();
    }
}
