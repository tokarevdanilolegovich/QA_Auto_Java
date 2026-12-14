package ComplexTasks.Task3;

import java.util.*;

public class StudentGrade<T extends Number> {
    private T grade;
    private String name;
    private String subject;
    public StudentGrade(T grade,String name,String subject){
        this.grade = grade;
        this.name = name;
        this.subject = subject;
    }
    public T getGrade(){
        return this.grade;
    }
    public String getName(){
        return this.name;
    }
    public String getSubject(){
        return this.subject;
    }
}
