package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task8 {
    public static void main(String[] args){
        java.util.stream.Stream.of(2,4,6,1,8,10)
                .takeWhile(x -> x % 2 == 0)
                .forEach(System.out::println);
    }
}
//2
//4
//6
//Стрим работает лениво,как только появляется условие,которое не выполняется,мы останавливаемся