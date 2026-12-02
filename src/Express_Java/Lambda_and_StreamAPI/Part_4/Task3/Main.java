package Express_Java.Lambda_and_StreamAPI.Part_4.Task3;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        List<Integer> list = new LinkedList<>();
        for(int i = 0;i< 100;i++){
            list.add(i);
        }
        double average = list.stream()
                .collect(Collectors.averagingInt(n -> n));
        System.out.println(average);
    }
}
