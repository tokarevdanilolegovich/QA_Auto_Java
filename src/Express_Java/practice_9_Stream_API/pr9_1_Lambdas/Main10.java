package Express_Java.practice_9_Stream_API.pr9_1_Lambdas;

import java.io.IOException;
import java.util.*;

public class Main10 {
    interface X{
        void run() throws IOException;

    }

    public static void main(String[] args){
        X x = () -> { throw new IOException("io");};
        try{
            x.run();
        }catch(Exception e){
            System.out.println(e.getClass().getSimpleName());
        }
    }
}
