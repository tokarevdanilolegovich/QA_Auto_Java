package Express_Java.Lambda_and_StreamAPI.Part_1.Task3_Predicate;

import java.util.*;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args){
        Predicate<Integer> check = ( a) ->  a % 2 == 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число для проверки на четность: ");
        int number = scanner.nextInt();
        System.out.println(check.test(number));
    }

}
