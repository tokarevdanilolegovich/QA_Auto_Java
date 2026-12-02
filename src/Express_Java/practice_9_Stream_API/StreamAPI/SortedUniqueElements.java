package Express_Java.practice_9_Stream_API.StreamAPI;

import java.util.*;
import java.util.stream.Collectors;

public class SortedUniqueElements {
    //Список с дублирующими значениями
    //Вывести все уникальные значения в отсортированном порядке
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(3,2,3,1,4,2,5);

        List<Integer> uniqueSorted = numbers.stream()
                .distinct()
                .peek(n -> System.out.println("distinct: " + n))
                .sorted()
                .peek(n -> System.out.println("sorted: " + n))
                .collect(Collectors.toList());

        System.out.println(uniqueSorted);
    }

}
