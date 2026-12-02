package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.Supplier;

public class Task9 {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("A"); //StringBuilder("A")

        Supplier<String> s1 = sb::toString;
        Supplier<String> s2 = () -> sb.append("B").toString(); //в sb кладётся StringBuilder("A") и дальше делается append("B")


        System.out.println(s1.get());//A
        System.out.println(s2.get());//AB
        System.out.println(s1.get());//AB
        System.out.println(s2.get());//ABB
    }
}
