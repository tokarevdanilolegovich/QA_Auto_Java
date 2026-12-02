package Express_Java.Lambda_and_StreamAPI.Part_3.Task5;

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<Integer> numbers = new ArrayList<>(List.of(1,150,163,500,598,345));
        boolean parity = numbers.stream()
                .anyMatch(s -> s % 2 == 0);
        System.out.println("Чётность: " + parity);

    }
}
