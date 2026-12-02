package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.util.*;

public class Main7 {
    private final String name = "Outer";

    void test(){
        Runnable r = () -> System.out.println(this.name);
        r.run();
    }

    public static void main(String[] args){
        new Main7().test();
    }

}
