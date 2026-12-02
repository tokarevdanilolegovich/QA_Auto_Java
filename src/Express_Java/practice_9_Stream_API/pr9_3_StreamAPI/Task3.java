package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task3 {
    public static void main(String[] args){
        var s = java.util.stream.Stream.of(1,2,3);

        System.out.println(s.count());//3
        s.forEach(System.out::println);//IllegalStateException
        /*
        Это оба терминальных метода,и после терминального метода count() поток закрывается и уже не может быть использован
         */
    }
}
