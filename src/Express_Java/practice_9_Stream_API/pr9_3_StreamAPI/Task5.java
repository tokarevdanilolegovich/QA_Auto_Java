package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task5 {
    public static void main(String[] args){
        var lists = java.util.List.of(
                java.util.List.of("a", "b"),
                java.util.List.of("c"),
                java.util.List.of("d","e")

        );
        System.out.println(
                lists.stream()// [["a","b"],["c"],["d","e"]]
                    .map(java.util.List::stream) // [["a","b"],["c"],["d","e"]]стрим мз 3 элементов
                    .count()//3 - 3 листа -> 3 элемента
        );
        System.out.println(
                lists.stream() // [["a","b"],["c"],["d","e"]]
                        .flatMap(java.util.List::stream) //["a","b","c","d","e"]
                        .count() //5 -> лист из 5 элементов
        );
    };
}
