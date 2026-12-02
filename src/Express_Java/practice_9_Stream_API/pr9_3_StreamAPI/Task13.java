package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task13 {
    public static void main(String[] args){
        var list = java.util.List.of("aa","ab","ac");

        var m = list.stream()
                .collect(java.util.stream.Collectors.toMap(
                        s -> s.substring(0,1),
                        s -> s,
                        (left,right) -> left
                        /*
                        Третий ((left, right) -> left) — функция разрешения конфликтов при совпадении ключей.
                        Поскольку все три элемента дают ключ "a", при добавлении второго ("ab") и третьего ("ac") возникает коллизия ключей.
                        Правило (left, right) -> left оставляет первое пришедшее значение (left), поэтому в итоговой карте m будет {a=aa}.
                         */
                ));
        System.out.println(m);
    }
}
