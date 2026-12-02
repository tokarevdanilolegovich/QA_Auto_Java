package Express_Java.practice_10_Multithreads.Task2_Synchronized;

import java.util.*;

public class SafeCounter {
    //методы по увеличению и уменьшению значения
    //задача реализовать решение в многопоточной среде
    private int count = 0;

    public synchronized void increment(){
        this.count++;
    }
    public synchronized void decrement(){
        this.count--;
    }

    public synchronized int getCount(){
        return this.count;
    }
}
