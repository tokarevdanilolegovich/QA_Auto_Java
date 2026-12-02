package Express_Java.practice_10_Multithreads.practice10_2;

import java.util.*;

public class T1 {
    public static void main(String[] args){

        Runnable task = () -> {
            System.out.println("Task");
        }; // это рецепт
        //но повар этот рецепт  не исполнил
        System.out.println("Main");
    }
}
