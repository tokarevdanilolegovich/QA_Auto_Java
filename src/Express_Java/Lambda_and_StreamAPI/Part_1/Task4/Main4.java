package Express_Java.Lambda_and_StreamAPI.Part_1.Task4;

import java.util.*;
import java.util.function.Function;

public class Main4 {
    public static void main(String[] args){
        Function<String,Integer> stringToLength = s -> s.length();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку для подсчёта её длины: ");
        String string = scanner.nextLine();
        System.out.println(stringToLength.apply(string));
    }
}
