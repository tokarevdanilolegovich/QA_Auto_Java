package Express_Java.practice_9_Stream_API.pr9_3_StreamAPI;

import java.util.*;

public class Task14 {
    public static void main(String[] args){
        var list = java.util.List.of("aa","ab","ac");

        var m = list.stream()
                .collect(java.util.stream.Collectors.toMap(
                        s -> s.substring(0,1),
                        s -> s,
                        (left,right) -> {

                            if(left.charAt(1)!= 'b' ){
                                return "new";
                            }
                            else{
                                return left;
                            }
                        }

                ));
        System.out.println(m);
    }
}
