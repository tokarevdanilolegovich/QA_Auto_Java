package Express_Java.Lambda_and_StreamAPI.Part_2.Task1;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args){
        var finalList = List.of("string1","string2","abcde","12341","12342","12343","1234","123","asdfg1","A1B2C3").stream()
                .filter(s -> s.length() > 5)
                .collect(Collectors.toList());

        System.out.println(finalList);
    }
}
