package Express_Java.Lambda_and_StreamAPI.Part_3.Task1;

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<Integer> numbers = new ArrayList<>();
        for(int i = 0;i < 100; i++){
            numbers.add(i*3);
        }
        int maxNumber = numbers.stream()
                .max(Comparator.naturalOrder())
                .get();
        System.out.println(maxNumber);

    }
}
