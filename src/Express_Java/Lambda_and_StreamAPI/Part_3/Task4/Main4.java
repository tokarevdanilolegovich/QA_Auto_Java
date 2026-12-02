package Express_Java.Lambda_and_StreamAPI.Part_3.Task4;

import java.util.*;

public class Main4 {
    public static void main(String[]args){
        List<String> strings = new LinkedList<>(List.of("ABC","BCA","BBB","BNB","BTC"));

        Optional<String> startsFromB = strings.stream()
                .filter(s -> s.startsWith("B"))
                .findFirst();
        System.out.println(startsFromB.get());
    }
}
