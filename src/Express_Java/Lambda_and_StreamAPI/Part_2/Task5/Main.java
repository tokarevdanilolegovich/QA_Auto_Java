package Express_Java.Lambda_and_StreamAPI.Part_2.Task5;

import java.util.*;

public class Main {
    public static void main(String[]args){
        List<Integer> numbers = new LinkedList<>();
        for(int i = 1; i<10;i++){
            for(int c = 1; c < 6; c++){
                numbers.add(c);
            }
        }
        List<Integer> distinctedNumbers = numbers.stream()
                .distinct()
                .toList();
        System.out.println(distinctedNumbers);
    }
}
