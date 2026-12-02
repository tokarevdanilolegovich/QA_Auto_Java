package Express_Java.Multithreading.Task4;

import java.util.*;

public class Task4 {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Runnable r1 = () -> {
            for(int i = 0;i<1000;i++){
                counter.increment();
            }
        };

        Runnable r2 = () -> {
            for(int i = 0;i<1000;i++){
                counter.increment();
            }
        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Финальное значение после работы двух тредов: " + counter.getCounter());
    }
}
