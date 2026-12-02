package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task15 {
    public static void main(String[] args){
        var list = java.util.List.of("aa","ab","ac","bs","bb");

        var m = list.stream()
                .collect(java.util.stream.Collectors.groupingBy(s -> s.substring(0,1)));
        System.out.println(m);
    }
}
