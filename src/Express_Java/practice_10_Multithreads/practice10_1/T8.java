package Express_Java.practice_10_Multithreads.practice10_1;

import java.util.*;

public class T8 {
    public static void main(String[] args) throws Exception{
        Thread t = new Thread(() -> {
            while(!Thread.currentThread().isInterrupted()){
                //busy work
            }
            System.out.println("stopped");
        });

        t.start(); //создаётся поток и начинается его исполнение, isInterrupted = false
        Thread.sleep(50);//isInterrupted = false
        t.interrupt();//isInterrupted = true,при повторном while условие не выполнится и мы выйдем из цикла
        t.join(); //ждём завершения потока t и распечатаем stopped и завершаем поток
        System.out.println("main");//только после того,как мы дождались завершения поток t в t.join(),
        // печатаем "main" (как раз в основном главном потоке main)
    }
}
