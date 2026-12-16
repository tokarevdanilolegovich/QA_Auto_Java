package ComplexTasks.Task5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static java.util.stream.Collectors.toSet;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryServiceTest {
    Product product1;
    Product product2;
    Product product3;
    Product product4;
    Product product5;
    InventoryService service;
    @BeforeEach
    void setup(){
        product1 = new Product("Soap",10.0,"Hygiene");
        product2 = new Product("Pen",15.0,"Writing");
        product3 = new Product("Toothpaste",5.2,"Writing");
        product4 = new Product("Beef",250.0,"Food");
        product5 = new Product("Soap",10.0,"Hygiene");

        service = new InventoryService();
        service.addProduct(product2);
        service.addProduct(product3);
        service.addProduct(product4);
        service.addProduct(product5);
    }

    // ---- addProduct ----
    @Test
    void testAddValidProductToOpenWarehouse(){
        service.addProduct(product1);
        List<Product> hygiene = service.fetchProduct("Hygiene");
        assertFalse(hygiene.isEmpty());
        assertTrue(hygiene.stream().anyMatch(p -> p.getName().equals("Soap")));
    }
    @Test
    void testAddValidProductToClosedWarehouse(){
        service.setIsInventoryOpen(false);
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.addProduct(product1));
        assertTrue(ex.getMessage().contains("closed"));
    }
    @Test
    void testAddNullProduct(){
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.addProduct(null));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void testAddNullCategoryProduct(){
        Product product = new Product("Laptop",15000.0,null);
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.addProduct(product));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void testAddEmptyCategoryProduct(){
        Product product = new Product("Laptop",15000.0,"");
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.addProduct(product));
        assertTrue(ex.getMessage().contains("empty"));
    }
    @Test
    void testAddNullNameProduct(){
        Product product = new Product(null,15000.0,"cat1");
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.addProduct(product));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void testAddEmptyNameProduct(){
        Product product = new Product("",15000.0,"cat1");
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.addProduct(product));
        assertTrue(ex.getMessage().contains("empty"));
    }

    // ---- fetchProduct(String category) : получить товары по категории ----
    @Test
    void testFetchExistingCategoryReturnsItsProducts(){
        List<Product> writing = service.fetchProduct("Writing");
        assertEquals(2, writing.size());
        assertTrue(writing.stream().anyMatch(p -> p.getName().equals("Pen")));
        assertTrue(writing.stream().anyMatch(p -> p.getName().equals("Toothpaste")));
    }
    @Test
    void testFetchExistingCategoryHygieneReturnsSoap(){
        List<Product> hygiene = service.fetchProduct("Hygiene");
        assertFalse(hygiene.isEmpty());
        assertTrue(hygiene.stream().allMatch(p -> p.getName().equals("Soap")));
    }
    @Test
    void testFetchAbsentCategoryThrows(){
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.fetchProduct("Absent category"));
        assertTrue(ex.getMessage().contains("category"));
    }
    @Test
    void testFetchNullCategoryThrows(){
        OutOfStockException ex = assertThrows(OutOfStockException.class,() -> service.fetchProduct(null));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void testFetchEmptyCategoryThrows(){
        assertThrows(OutOfStockException.class,() -> service.fetchProduct(""));
    }

    // ---- filterProduct(minPrice,maxPrice) : фильтр по цене ----
    @Test
    void testValidRangeFilter(){
        assertEquals(Set.of(product2.getName(), product5.getName()),
                service.filterProduct(6,245).stream().map(Product::getName).collect(toSet()));
    }
    @ParameterizedTest
    @ValueSource(doubles = {5.2,10.0})
    void testRangeBoundariesFilter(double x){
        assertEquals(1,service.filterProduct(x,x).size());
    }
    @Test
    void testEmptyRangeFilter(){
        assertEquals(0,service.filterProduct(10.01,14.0).size());
    }
    @Test
    void testBrokenRangeMinIsMoreThanMax(){
        assertEquals(List.of(),service.filterProduct(15,1));
    }
    @Test
    void testNothingFitsToRangeFilter(){
        assertEquals(List.of(),service.filterProduct(100,200));
    }
    @Test
    void testEmptyServiceFilter(){
        InventoryService emptyService = new InventoryService();
        assertEquals(List.of(),emptyService.filterProduct(0,1000));
    }
    @Test
    void testEverythingFitsFilter(){
        assertEquals(4,service.filterProduct(0,1000).size());
    }
    @Test
    void testEqualsPricesProductFilter(){
        Product product6 = new Product("Soap",10.0,"Hygiene");
        service.addProduct(product6);
        assertEquals(2,service.filterProduct(10,10).size());
    }
}
