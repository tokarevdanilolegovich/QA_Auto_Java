package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task6 {
    public static void main(String[] args){
        var words = java.util.List.of("java","qa","stream");//["java","qa","stream"]

        words.stream()
                .map(String::length)// Один к одному: "java" -> 4, "qa" -> 2, "stream" -> 6
                .forEach(System.out::println);
    }
}
//4
//2
//6