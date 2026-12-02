package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;
import java.util.function.IntSupplier;

public class Main1 {
    public static void main(String[] args){
        int base = 10;
        IntSupplier s = () -> base +5;
        System.out.println(s.getAsInt());
    }
}
