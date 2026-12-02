package Express_Java.Lambda_and_StreamAPI.Part_4.Task1;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        List<String> strings = new LinkedList<>(List.of("abc","ABC","abb","ABB","Cbb","CBB","123","1234","12345","kimo","kimi"));
        var map = strings.stream()
                .collect(Collectors.groupingBy(s -> s.substring(0,1)));

        System.out.println(map);
    }
}
