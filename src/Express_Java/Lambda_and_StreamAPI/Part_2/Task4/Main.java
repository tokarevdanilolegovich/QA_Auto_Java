package Express_Java.Lambda_and_StreamAPI.Part_2.Task4;

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<Integer> numbers = new LinkedList<>();
        for(int i = 0; i < 100;i++){
            numbers.add(i);
        }
        List<Integer> squaredNumbers = numbers.stream()
                .map(s -> s * s)
                .toList();
        System.out.println(squaredNumbers);
    }
}
