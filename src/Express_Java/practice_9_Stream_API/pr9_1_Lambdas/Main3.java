package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntSupplier;

public class Main3 {
    public static void main(String[] args) {
        AtomicInteger x = new AtomicInteger(0);
        IntSupplier s = () -> x.incrementAndGet();

        System.out.println(s.getAsInt());
        System.out.println(s.getAsInt());
        System.out.println(x.get());
    }
}
