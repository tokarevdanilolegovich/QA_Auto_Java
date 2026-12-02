package Express_Java.Lambda_and_StreamAPI.Part_4.Task2;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        List<Integer> numbers = new LinkedList<>();
        for(int i = 1; i < 25; i++){
            numbers.add(i);
        }
        var parityMap = numbers.stream()
                .collect(Collectors.groupingBy(s -> s % 2 == 0));
        System.out.println(parityMap);
    }
}
