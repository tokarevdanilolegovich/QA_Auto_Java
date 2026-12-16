package ComplexTasks.Task5;

import java.util.*;

public class InventoryService {
    private boolean isInventoryOpen = true;


    public void setIsInventoryOpen(boolean flag){
        this.isInventoryOpen = flag;
    }

    private Map<String, List<Product>> inventories = new HashMap<>();




    public synchronized  void addProduct(Product product) throws OutOfStockException{
        if(!isInventoryOpen){
            throw new OutOfStockException("Inventory is closed");
        }
        if(product == null || product.getCategory() == null || product.getCategory().isEmpty()
                || product.getName() == null || product.getName().isEmpty()){

            throw new OutOfStockException("Product can't be null or empty");
        }
        inventories.computeIfAbsent(product.getCategory(), category -> new ArrayList<>()).add(product);
    }



    public synchronized  List<Product> fetchProduct(String category){
        if (category == null || category.isEmpty() || !inventories.containsKey(category) || inventories.get(category).isEmpty()) {
            throw new  OutOfStockException("No products in category: " + category);
        }
        return List.copyOf(inventories.get(category));
    }



    public synchronized  List<Product> filterProduct(double minPrice,double maxPrice) {
        return inventories.values().stream()
                .flatMap(list -> list.stream())
                .filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice)
                .toList();
    }

}
