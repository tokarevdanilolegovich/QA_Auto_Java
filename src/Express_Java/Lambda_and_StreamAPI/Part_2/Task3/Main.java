package Express_Java.Lambda_and_StreamAPI.Part_2.Task3;

import java.util.*;

public class Main {
    public static void main(String[] args){
        List<String> strings = new LinkedList<>();
        String str = "";
        for(int i = 0; i < 15; i++){
            str = str + i;
            strings.add(str);
        }
        List<Integer> finalList = strings.stream()
                .map(s -> s.length())
                .toList();

        System.out.println(finalList);
    }
}
