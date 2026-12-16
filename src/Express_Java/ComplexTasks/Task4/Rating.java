package ComplexTasks.Task4;

import java.util.*;

public class Rating<T extends Number>{
    private T value;
    public Rating(T value){
        this.value = value;
    }
    public T getValue(){
        return this.value;
    }
}
