package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class T8 {
    public static void main(String[] args)throws Exception{
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Future<String> future = executor.submit(() ->{
            Thread.sleep(1000);
            return "A";
        });

        System.out.println("B");
        System.out.println(future.get());//блокируем все потоки и ждём результата от future
        System.out.println("C");

        executor.shutdown();
    }
}
//создаётся main
//создаётся thread-1 и thread-2 в пуле 1
//в один из двух threads подаётся задача на return "A"
//main печатает B
//main печатает future.get() - то есть ждёт выполнения потока взявшего задачу на возврат A
//main печатает C