package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task2 {
    public static void main(String[] args){
        java.util.stream.Stream.of("d2","a2","b1","b3","c")
                .map(s ->{
                    System.out.println("map: " +s);
                    return s.toUpperCase();
                })
                .anyMatch(s -> {
                    System.out.println("anyMatch: " + s);
                    return s.startsWith("A");
                });
    }
}
//map: d2
//anyMatch: D2
//map: a2
//anyMatch: A2
//return s.startsWith("A"); возвращает true и программа останавливается
//anyMatch - стрим продолжается пока startsWith("A") не вернёт true,когда условие будет выполнено,стрим остановится