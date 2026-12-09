package ProblemsSolving.Task5;

import java.util.*;

public class Person {
    private String name;
    private int age;
    public Person(String name,int age){
        this.name = name;
        this.age = age;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public void updateAge(){
        this.age = age + 1;
    }
}
