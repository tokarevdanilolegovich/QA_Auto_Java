package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task9 {
    public static void main(String[] args){
        java.util.stream.Stream.of("b","a","b","c","a","d")
                .distinct()
                .limit(3)
                .forEach(System.out::println);
    }
}
