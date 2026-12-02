package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.UnaryOperator;

public class Task7 {
    public static void main(String[] args){
        int[] a = {1,2,3};// a -> int[]@1234 -> {1,2,3}

        UnaryOperator<int[]> op = arr ->{ //arr - это локальная переменная этого метода,то есть вне метода arr не существует
            //arr = int[]@1234 -> {1,2,3}
            arr[0] = 99;//int[]@1234 -> {99,2,3}
            return arr;
        };
        int[]b = op.apply(a);// b -> {99,2,3}
        System.out.println(Arrays.toString(a)); //99 2 3
        System.out.println(Arrays.toString(b));//99 2 3
        System.out.println(a == b);//true  a = int[]@1234, b = int[]1234
    }
}
