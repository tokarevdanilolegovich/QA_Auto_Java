package Express_Java.Multithreading;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Task6 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> numbers = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9));
        ExecutorService exSer = Executors.newFixedThreadPool(3);
        AtomicInteger atomicCount = new AtomicInteger(0);

        Future<Integer> future1 = exSer.submit(() -> {
            int sum = 0;
            for(int i = 0; i<3;i++){
                int value = numbers.get(i);
                sum+=value;
                System.out.println("Индекс: " + i +", Значение: " + value);
                atomicCount.incrementAndGet();

            }
            return sum;
        });

        Future<Integer> future2 = exSer.submit(() -> {
            int sum = 0;
            for(int i = 3;i<6;i++){
                int value = numbers.get(i);
                sum+=value;
                System.out.println("Индекс: " + i + ", Значение: " + value);
                atomicCount.incrementAndGet();
            }
            return sum;
        });
        Future<Integer> future3 = exSer.submit(() ->{
            int sum = 0;
            for(int i = 6;i<9;i++){
                int value = numbers.get(i);
                sum+=value;
                System.out.println("Индекс: " + i + ", Значение: " + value);
                atomicCount.incrementAndGet();
            }
            return sum;
        });

        System.out.println("Общая сумма обработанных элементов: " + (future1.get()+future2.get()+future3.get()));
        System.out.println("Общее колчиство обработанных элементов: " + atomicCount.get());
        exSer.shutdown();


        }

    }

