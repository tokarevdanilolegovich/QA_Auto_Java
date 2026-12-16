package ComplexTasks.Task5;

import java.util.*;

public class Product {
    private String name;
    private double price;
    private String category;
    public Product(String name,double price,String category){
        this.name = name;
        this.price = price;
        this.category = category;
    }
    public String getName(){
        return this.name;
    }
    public double getPrice(){
        return this.price;
    }
    public String getCategory(){
        return this.category;
    }
}
