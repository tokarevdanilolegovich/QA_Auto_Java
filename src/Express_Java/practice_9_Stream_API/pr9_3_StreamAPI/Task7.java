package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task7 {
    public static void main(String[] args){
        var lines = java.util.List.of("java stream","flat map"); //["java stream","flat map"]

        lines.stream()
                .flatMap(line -> java.util.Arrays.stream(line.split(" ")))// stream(["java", "stream"] , stream(["flat","map"]) ->
                //flatMap плющит два стрима и получаем stream("java","stream","flat","map")
                .forEach(System.out::println);
    }
}
