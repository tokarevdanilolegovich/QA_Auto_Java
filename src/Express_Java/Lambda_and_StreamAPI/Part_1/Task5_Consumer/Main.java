package Express_Java.Lambda_and_StreamAPI.Part_1.Task5_Consumer;

import java.util.*;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args){
        Consumer<String> string = s -> {System.out.println(s);};
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку для печати: ");
        String stringForPrinting = scanner.nextLine();
        string.accept(stringForPrinting);
    }
}
