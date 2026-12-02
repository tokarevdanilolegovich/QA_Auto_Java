package Express_Java.practice_9_Stream_API.StreamAPI;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //1. Создать список целых чисел
        //2. Отфильтровать все чётные числа
        //3. Суммировать их

        //Промежуточные : фильтрация по четности
        //Терминальные: суммирование

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        int sum1 = numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(n -> Integer.valueOf(n))
                .sum();

        System.out.println(sum1);
    }
}
