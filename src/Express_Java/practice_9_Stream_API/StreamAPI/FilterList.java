package Express_Java.practice_9_Stream_API.StreamAPI;

import java.util.*;
import java.util.stream.IntStream;

public class FilterList {public static void main(String[] args) {
    //1. Создать список целых чисел
    //2. Отфильтровать все чётные числа
    //3. Суммировать их

    //Промежуточные : фильтрация по четности
    //Терминальные: суммирование

    List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
    IntStream stream = numbers.stream()
            .filter(n -> {
                System.out.println("filter: " + n);
                return n % 2 == 0;
            })
            .mapToInt(n -> {
                System.out.println("mapToInt: " + n);
                return Integer.valueOf(n);
            });

    System.out.println("Стрим создан, но терминальный метод ещё не вызван");

    int sum2 = stream.sum();

    System.out.println(sum2);
}
}

