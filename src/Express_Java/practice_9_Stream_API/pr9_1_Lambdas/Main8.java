package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;

public class Main8 {
    private final String name = "Outer";

    void test(){
        Runnable r = new Runnable(){
            private final String name = "Inner";
            @Override public void run(){
                System.out.println(this.name);
            }
        };
        r.run();
    }
    public static void main(String[] args){
        new Main8().test();
    }
}
