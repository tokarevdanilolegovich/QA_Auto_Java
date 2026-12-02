package Express_Java.practice_9_Stream_API.StreamAPI;

import java.util.*;
import java.util.stream.Collectors;

public class GroupByGender {
    // Список строк с именами и полом "John:M","Sara:F"
    // 1. Сгруппировать в мапу по полу Map<String пол, List<String> список имен>

    public static void main(String[] args) {
        List<String> names = Arrays.asList("John:M", "Sarah:F");

        Map<String,List<String>> groupedByGender = names.stream()
                .collect(Collectors.groupingBy(
                        name -> name.split(":")[1],
                        Collectors.mapping(name -> name.split(":")[0], Collectors.toList())
                ));
        System.out.println(groupedByGender);
    }
}