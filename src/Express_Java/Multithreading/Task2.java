package Express_Java.Multithreading;

import java.util.*;

public class Task2 {
    public static void main(String[] args){
        Runnable r1 = () -> {
            for(int i = 0;i <5;i++){
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("A");

            }

        };
        Runnable r2 = () -> {
          for(int i = 0;i < 5; i++){
              try {
                  Thread.sleep(500);
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }
              System.out.println("B");
          }
        };
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
    }
}
