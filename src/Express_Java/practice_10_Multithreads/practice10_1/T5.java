package Express_Java.practice_10_Multithreads.practice10_1;

import java.util.*;

public class T5 {
    static final Object lock = new Object();
    static boolean ready = false;

    public static void main(String[] args) throws Exception{
        Thread waiter = new Thread(() -> {
            synchronized(lock){
                if(!ready){
                    try{ lock.wait();} catch (InterruptedException ingored){}
                }
                System.out.println("go");
            }
        });

        Thread notifier = new Thread(() -> {
            synchronized(lock){
                ready = true;
                lock.notify();
            }
        });

        waiter.start();
        notifier.start();

        waiter.join();
        notifier.join();
    }
}
/*
КАК ДОЛЖНО БЫТЬ:
waiter усыпляет lock - lock.wait() если ready = false
notifier ставит ready = true и пробуждает lock - lock.notify()

waiter продолжается и печатает "go", так как lock проснулся


 */