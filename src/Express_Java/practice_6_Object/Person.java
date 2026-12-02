package Express_Java.practice_6_Object;

import java.util.*;

public class Person {
    private String name;
    private Integer age;

    Person(String name, Integer age){
        this.name = name;
        this.age = age;
    }
    @Override
    public String toString(){
        return "Name: " + this.name + ", age: " +this.age;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        else if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        Person that = (Person) obj;
        return this.name.equals(that.name) && this.age.equals(that.age);
    }

    @Override
    public int hashCode(){
        int result = name != null ? name.hashCode(): 0;
        return result * 31 + age;

    }
    @Override
    public Person clone(){
        return new Person(this.name , this.age);
    }


}
