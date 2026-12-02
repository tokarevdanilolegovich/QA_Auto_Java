package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class T6 {
    public static void main(String[] args) throws Exception{
        //стартует главный поток main
        ExecutorService executor = Executors.newFixedThreadPool(1);
        //создаём пул потоков с 1 потоком

        executor.submit(() -> {System.out.println("A");
            System.out.println(Thread.currentThread().getName());
        });

        executor.submit(() -> {System.out.println("B");
            System.out.println(Thread.currentThread());
        });

        executor.submit(() -> {System.out.println("C");
            System.out.println(Thread.currentThread());
        });

        executor.shutdown();
    }
}
//программа начинается с потока main
/*
создаём пул в котором появляется 1 поток:
thread-1

submit отправляет задачу в поток
thread-1, task1(печать A)

submit отправляет новую задачу в поток
thread-1, task1(A),task2(B)

submit отправляет новую задачу в поток
thread-1, task1(A),task2(B),task3(C)


 */