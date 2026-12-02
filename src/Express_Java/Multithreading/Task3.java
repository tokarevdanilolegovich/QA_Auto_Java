package Express_Java.Multithreading;

import java.util.*;

public class Task3 {
    volatile static boolean stop = false;
    public static  void setStop(){
        stop = true;
    }
    public static void main(String[] args) throws InterruptedException {
       Runnable workingThread = () -> {
           int counter = 0;
           while(!stop){
               counter++;
               System.out.println(counter);
           }
           System.out.println("Итоговый counter: " + counter);
       };
       Thread thread = new Thread(workingThread);
       thread.start();
       Thread.sleep(2000);
       setStop();


    }
}
