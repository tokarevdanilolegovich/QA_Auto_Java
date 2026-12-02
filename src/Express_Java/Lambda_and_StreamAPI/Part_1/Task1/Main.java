package Express_Java.Lambda_and_StreamAPI.Part_1.Task1;

import java.util.*;

public class Main {
    public static void main(String[] args){
        MathOperation add = ( a,  b) ->  a + b;
        MathOperation deduct = (a,b) -> a - b;
        MathOperation multiply = (a,b) -> a * b;
        MathOperation divide = (a, b) -> a / b;

        System.out.println(add.calculate(5,5));
        System.out.println(deduct.calculate(5,5));
        System.out.println(multiply.calculate(5,5));
        System.out.println(divide.calculate(5,5));
    }

}
