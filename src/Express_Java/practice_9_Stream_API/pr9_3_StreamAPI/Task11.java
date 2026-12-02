package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task11 {
    public static void main(String[] args){
        var list = java.util.List.of(1,2,3,4,5);

        list.parallelStream().forEach(System.out::print); //порядок вывода непредсказуемый,потому что parallel
        System.out.println();

        list.parallelStream().forEachOrdered(System.out::print);//будет отсортировано 12345
        System.out.println();
    }


}
