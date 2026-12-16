package ComplexTasks.Task5;

import java.util.*;

public class Main {
    public static void main(String[] args){
        Product product1 = new Product("Soap",10.0,"Hygiene");
        Product product2 = new Product("Pen",15.0,"Writing");
        Product product3 = new Product("Toothpaste",5.2,"Writing");
        Product product4 = new Product("Beef",250.0,"Food");
        InventoryService service = new InventoryService();
        service.addProduct(product1);
        service.addProduct(product2);
        service.addProduct(product3);
//        System.out.println(service.fetchProduct(product3).getFirst().getName());
//        System.out.println(service.filterProduct(6.0,14.0).getFirst().getName());
        service.setIsInventoryOpen(true);
        try{
            service.addProduct(product4);

        }catch(OutOfStockException ex){
            System.err.println(ex.getMessage());
        }
        System.out.println(service.fetchProduct(new Product("Cake",10.0,"Hygiene")));

    }
}
