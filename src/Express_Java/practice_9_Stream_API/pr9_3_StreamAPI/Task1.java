package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task1 {
    public static void main(String[] args){
        var list = java.util.List.of("a1","b2","a2");

        list.stream()
                .filter(s -> s.startsWith("a"))
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);
    }
}
//A1
//A2