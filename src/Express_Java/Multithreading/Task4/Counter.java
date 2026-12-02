package Express_Java.Multithreading.Task4;

import java.util.*;

public class Counter {
    private int counter = 0;


    public synchronized void increment(){
        counter++;
    }

    public synchronized int getCounter(){
        return this.counter;
    }
}
