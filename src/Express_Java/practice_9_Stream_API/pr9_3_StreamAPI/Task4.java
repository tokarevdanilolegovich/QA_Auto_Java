package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task4 {
    public static void main(String[] args){
        int r = java.util.stream.IntStream.rangeClosed(1,4) //{1,2,3,4}
                .reduce(10, (a,b) -> a - b);
        System.out.println(r);
    }
}
/*
element = 1: a = 10, b = 1 ||| result = a - b = 10 - 1 = 9
element = 2: a = 9, b = 2 |||| result = a - b = 9 - 2 = 7
element = 3: a = 7, b = 3 |||| result = 7 - 3 = 4
element = 4: a = 4, b = 4 |||| result = 4 - 4 = 0


 */
//
