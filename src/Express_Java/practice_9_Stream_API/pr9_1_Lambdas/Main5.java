package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;
import java.util.concurrent.Callable;
import java.util.function.Supplier;

public class Main5 {
    static void call(Supplier<Integer> s){
        System.out.println("S" + s.get());
    }
    static void call(Callable<Integer> c) throws Exception {
        System.out.println("C" + c.call());
    }

    public static void main(String[] arg) throws Exception{
        //call(() -> 7); //из двух перегруженных методов call() компилятор пытается выбрать по возвращаемому типу данных
        //но у обоих это Integer и он не знает что выбрать
    }
}
