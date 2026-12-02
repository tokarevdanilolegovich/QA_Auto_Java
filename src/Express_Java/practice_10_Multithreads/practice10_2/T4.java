package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class T4 {
    public static void main(String[] args) throws Exception{

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> 10 + 20);

        System.out.println(future.get()); //блокирует,пока не получим return

        executor.shutdown();
    }
}
