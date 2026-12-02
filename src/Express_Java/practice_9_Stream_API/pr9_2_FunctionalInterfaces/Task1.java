package Express_Java.practice_9_Stream_API.pr9_2_FunctionalInterfaces;

import java.util.*;
import java.util.function.Predicate;

public class Task1 {
    public static void main(String[] args){
        Predicate<String> p1 = s -> {
            System.out.println("p1");
            return s.length()>3; //Ax ->false,
        };

        Predicate<String> p2 = s ->{
            System.out.println("p2");
            return s.startsWith("A");
        };

        System.out.println(p1.and(p2).test("Ax")); // and - && - исполнение начинается с этой строки с вызова метода test("Ax"),
        System.out.println("---");
        System.out.println(p1.and(p2).test("Alex"));

        //p1
        //проверка условия в p1,в p1 false(Ax > 3 -> false),раз в p1 false,то
        // в p2 мы даже не идём потому что там оператор and и JAVA уже понимает,что в p2 смысла идти нет,
        // так как в любом случае их && будет false
        //это называется короткое замыкание

    }
}
