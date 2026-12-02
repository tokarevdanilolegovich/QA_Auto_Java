package Express_Java.practice_10_Multithreads.Task4_Atomic;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounter {
    //считает количество операций по всем потокам
    private static final AtomicInteger count = new AtomicInteger(0);
    static int count1 = 0;
    public void increment(){
        count1++;
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for(int i = 0;i < 1000; i++){
                count.incrementAndGet();
                count1++;
            }
        });
        Thread t2 = new Thread(() ->{
            for(int i = 0;i <1000;i++){
                count.incrementAndGet();
                count1++;
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Количество атомарных операций: " + count);
        System.out.println("Количество неатомарных операций: " + count1);
    }
}
