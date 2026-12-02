package Express_Java.practice_10_Multithreads.Task6_Callable_and_Future;

import java.util.*;
import java.util.concurrent.*;

public class CallableFutureExample {

    //необходимо использовать не Thread,а ExecutorService для создания пула потоков

    //посчитать сложные расчёты днк,наша задача дождаться вычисления и получить результат

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Callable<Integer> dnaResult = () -> {
            System.out.println("Сложное вычисление DNA");
            Thread.sleep(10000);
            int randomDnaResult = new Random().nextInt();
            return randomDnaResult;
        };

        Future<Integer> future = executorService.submit(dnaResult);

        System.out.println("Результат DNA: " + future.get());

        executorService.shutdown();
    }

}
