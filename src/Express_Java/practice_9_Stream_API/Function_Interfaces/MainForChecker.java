package Express_Java.practice_9_Stream_API.Function_Interfaces;

import java.util.*;

public class MainForChecker {
    public static void main(String[] args){
        Checker isPositive = n -> n > 0;
        isPositive.printIfValid(5);
        isPositive.printIfValid(-1);
    }
}
