package Express_Java.Lambda_and_StreamAPI.Part_3.Task3;

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<Integer> numbers = new ArrayList<>(List.of(1,2,3,44,555,1000,3123123,-55,101010));
        int numbersSum = numbers.stream()
                .mapToInt(s -> s)
                .sum();
        System.out.println(numbersSum);
    }
}
