package Express_Java.Multithreading;

import java.util.*;

public class Task1 {
    public static void main(String[] args){
        Thread thread1 = new Thread(() -> {
            for(int i = 0; i < 5;i++){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Привет из потока!");
            }

        });

        thread1.start();

    }
}
