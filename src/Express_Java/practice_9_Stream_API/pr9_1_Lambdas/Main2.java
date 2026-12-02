package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;
import java.util.function.IntSupplier;

public class Main2 {
    public static void main(String[] args){
        int base = 10;
        IntSupplier s = () -> base + 1;
        //base++; - java: local variables referenced from a lambda expression must be final or effectively final
        System.out.println(s.getAsInt());
    }
}
