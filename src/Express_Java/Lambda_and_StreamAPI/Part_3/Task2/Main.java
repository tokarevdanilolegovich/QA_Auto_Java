package Express_Java.Lambda_and_StreamAPI.Part_3.Task2;

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<Integer> numbers = new ArrayList<>();
        for(int i = 50;i > -100; i--){
            numbers.add(i*2);
        }
        int minNum = numbers.stream()
                .min(Comparator.naturalOrder())
                .get();
        System.out.println(minNum);
        //System.out.println(numbers);
    }
}
