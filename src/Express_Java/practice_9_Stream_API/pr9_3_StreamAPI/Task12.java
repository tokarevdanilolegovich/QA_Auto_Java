package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task12 {
    public static void main(String[] args){
        var list = java.util.List.of("aa","ab","ac");

        var m = list.stream()
                .collect(java.util.stream.Collectors.toMap(
                        s -> s.substring(0,1), //здесь мы получаем ключ для мапы, 0 - это индекс,нижняя граница включительно из элемента "aa", 1 - это индекс,верхня граница,но не включительно
                        s -> s // здесь мы получаем уже значение, то есть берём элемент полностью
                ));
        System.out.println(m); //{a = a, b = bb, c = cc} - если бы ключи были разные
        //а так ключи будут одинаковыми и Java не может создать map с одинаковыми ключами
    }
}
