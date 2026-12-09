package ProblemsSolving.Task5;

import java.util.*;

public class DebugTask5 {
    public static void main(String[] args){
        Person person = new Person("Alice", 25);
        person.updateAge();
        System.out.println("Updated age: " + person.getAge());
    }
//    public static void updateAge(Person person){
//        person = new Person(person.getName(),person.getAge() + 1);
//    }
}
