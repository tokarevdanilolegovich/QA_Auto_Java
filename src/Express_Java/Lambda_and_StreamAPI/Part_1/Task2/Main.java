package Express_Java.Lambda_and_StreamAPI.Part_1.Task2;

import java.util.*;

public class Main {
    public static void main(String[] args){
        Runnable r = new Runnable(){
            @Override
            public  void run(){
                System.out.println("Println in Runnable");
            }


        };
        r.run();
    }
}


