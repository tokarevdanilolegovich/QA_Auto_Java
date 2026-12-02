package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.Function;

public class Task3 {
    public static void main(String[] args){
        Function<Integer, Integer> add2 = x -> x + 2; //получаем здесь 7 (5 + 2 )
        Function<Integer, Integer> mul3 = x -> x * 3; //получаем здесь 21 (7 из строки сверху * на 3)
        // -> первый вывод в консоль 21

        System.out.println(add2.andThen(mul3).apply(5)); //здесь формируется новая лямбда из лямбды на строке 8 и строке 9,
        //новая результирующая лямбда : add2.andThen(mul3) = x -> (x + 2) * 3
        //вызываем apply(5) -> (5 + 2) * 3 = 21
        System.out.println(add2.compose(mul3).apply(5));// add2.compose(mul3) = x -> (x*3)+2
        //вызываем apply(5) -> (5 * 3) + 2 = 17
    }
}
//второй вывод в консоль:
//метод compose() - сначала делаем то,что внутри него находится
//внутри compose(mul3) - mul3 - 5 * 3 = 15
//15 + 2 = 17
//-> второй вывод в консоль 17