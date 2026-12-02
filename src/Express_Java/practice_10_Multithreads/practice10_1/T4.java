package Express_Java.practice_10_Multithreads.practice10_1;

import java.util.*;



public class T4 {
    static final Object A = new Object();
    static final Object B = new Object();

    public static void main(String[] args) throws Exception{
        Thread t1 = new Thread(() -> {
            synchronized (A) {
                sleep(50);

                synchronized(B){
                    System.out.println("t1");
                }

            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (B) {
                sleep(50);
                synchronized(A){
                    System.out.println("t2");
                }

            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("main");
    }

    static void sleep(long ms){
        try{
            Thread.sleep(ms);
        }catch(InterruptedException ignored){

        }
    }
}
/*
t1 захватывает A и пытается захватить B
t2 захватывает B и пытается захватить A

возникает deadlock
 */