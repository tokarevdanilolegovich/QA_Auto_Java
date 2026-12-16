package ComplexTasks.Task6;

import java.time.LocalDate;
import java.util.*;

public class Task <T>{
    private T id;
    private String status;
    private String priority;
    private LocalDate date;
    public Task(T id,String status,String priority,LocalDate date){
        this.id = id;
        this.status = status;
        this.priority = priority;
        this.date = date;
    }
    public T getId(){
        return this.id;
    }
    public String getStatus(){
        return this.status;
    }
    public String getPriority(){
        return this.priority;
    }
    public LocalDate getDate(){
        return this.date;
    }
}
