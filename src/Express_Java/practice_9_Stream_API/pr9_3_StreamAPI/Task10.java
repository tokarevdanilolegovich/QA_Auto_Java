package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task10 {
    public static void main(String[] args){
        var result = java.util.stream.IntStream.of(3,1,2)
                .peek(x -> System.out.println("peek1: " + x))
                .sorted()
                .peek(x -> System.out.println("peek2: " + x))
                .sum();
        System.out.println("sum= " + result);
    }
}

/*
peek1: 3
sorted,чтобы можно было отсортировать мы должны сначала получить все элементы потока,так что переходим к следующему элементу
peek1: 1
peek1: 2
Собрали все элементы,sorted может делать сортировку
Происходит сортировка и элементы выстраиваются в порядке 1,2,3

Идём снова по порядку:
peek2: 1
peek2: 2
peek2: 3

sum вернёт 6
на новой строке распечатается:
sum= 6

peek1: 3
peek1: 1
peek1: 2
peek2: 1
peek2: 2
peek2: 3
sum= 6



 */
