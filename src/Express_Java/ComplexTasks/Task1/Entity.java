package ComplexTasks.Task1;

import java.util.*;

public abstract class Entity {
    private String name;
    private int age;
    private boolean isActive;
    public Entity(String name,int age,boolean isActive){
        this.name = name;
        this.age = age;
        this.isActive = isActive;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public boolean getIsActive(){
        return isActive;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setIsActive(boolean isActive){
        this.isActive = isActive;
    }
}
