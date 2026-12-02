package Express_Java.practice_10_Multithreads.practice10_1;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class T3 {
    static AtomicInteger x = new AtomicInteger(0);

    public static void main(String[] args) throws Exception{
        Thread a = new Thread(() -> { for(int i = 0;i< 1_000_000;i++) x.incrementAndGet();});
        Thread b = new Thread(() -> { for(int i = 0;i< 1_000_000;i++) x.incrementAndGet();});

        a.start();b.start();
        a.join();b.join();

        System.out.println(x);

    }
}
