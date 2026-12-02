package Express_Java.practice_10_Multithreads.practice10_1;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class T7 {
    public static void main(String[] args) throws Exception{
        ExecutorService pool = Executors.newFixedThreadPool(2);//pool-1-thread-1,pool-1-thread-2

        Future<String> f1 = pool.submit(() -> { //задачи, которые попадают в submit,они либо сразу выполняются свободным рабочим потоком
            //либо попадают в очередь
            Thread.sleep(100);
            return "A"; //вернёт "A"
        });

        Future<String> f2 = pool.submit(() -> "B"); //вернёт "B" . Future это обертка которая говорит нам,что значение будет возращено в будущем

        System.out.println(f1.get() + f2.get());//ждём результат от f1,потом конкатенируем с результатом f2

        pool.shutdown();
    }
}
