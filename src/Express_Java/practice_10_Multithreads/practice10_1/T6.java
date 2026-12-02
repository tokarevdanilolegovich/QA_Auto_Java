package Express_Java.practice_10_Multithreads.practice10_1;

import java.util.*;

public class T6 {
    static ThreadLocal<Integer> tl = ThreadLocal.withInitial(() -> 0);

    public static void main(String[] args) throws Exception{
        Runnable r = () -> {
            tl.set(tl.get() +1);
            tl.set(tl.get() +1);
            System.out.println(Thread.currentThread().getName() + "=" + tl.get());
        };

        Thread t1 = new Thread(r, "A");
        Thread t2 = new Thread(r, "B");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("main= " + tl.get());
    }

}
/*
ThreadLocal - когда хотим хранить переменные внутри потока
Внутри есть ThreadLocalMap,она хранит:
Key -> Value(переменная внутри потока)
ThreadLocal -> значение

Поток A: initial 0 -> два раза +1 -> Sout(A = 2) переменная изменилась только внутри потока
Поток B: initial 0 -> Два раза +1 -> Sout(B = 2) переменная изменилась только внутри потока
Поток main: main = 0, tl в потоке main остался 0
 */
