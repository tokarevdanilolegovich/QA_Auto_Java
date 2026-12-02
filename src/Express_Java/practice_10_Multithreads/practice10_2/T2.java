package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;

public class T2 {
    public static void main(String[] args){

        Thread thread = new Thread(() -> {
            System.out.println("Worker");
            System.out.println(Thread.currentThread().getName());
        });

        thread.run(); //run  не создаёт новый thread,он только запускает в текущем thread
        //запуск идёт в потоке main

        /*
        thread.start() - стартует новый поток и запускает его
         */

        System.out.println("Main");
        System.out.println(Thread.currentThread().getName());
    }
}
//Эта программа ОДНОпоточная