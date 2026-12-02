package Express_Java.Lambda_and_StreamAPI.Part_2.Task2;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        List<Integer> list = new LinkedList<>();
        for(int i = 0; i < 2000; i++){
            list.add(i);
        }
        List<Integer> finalList = list.stream()
                .filter(s -> s % 5 == 0)
                .toList();
        System.out.println(finalList);
    }
}
