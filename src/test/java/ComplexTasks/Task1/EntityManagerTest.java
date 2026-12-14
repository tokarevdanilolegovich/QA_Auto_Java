package ComplexTasks.Task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ТЕСТ КЕЙСЫ
 *
 * 1)Добавление элементов:
 * - добавить 1 элемент в пустой менеджер
 * - добавить 1 элемент в НЕпустой менеджер
 * - добавить 1 элемент несколькими потоками
 * (проверяем как мы интегрировали готовый класс CopyOnWriteArrayList в наш код)
 */
public class EntityManagerTest {
    EntityManager<Entity> manager;
    Entity expectedEntity;
    Entity expectedEntityNewObject;
    int initialLength;
    Entity actualEntity;
    int expectedLengthAdd;

    //FILTER FIELDS
    EntityManager<Entity> filterManager;
    Entity entity1;
    Entity entity2;
    Entity entity3;
    Entity entity4;
    Entity entity5;
    Entity entity6;
    Entity entity7;
    Entity entity1_5;

    @BeforeEach
    void setup(){
        manager = new EntityManager<>();
        initialLength = manager.getAll().size();
        expectedEntity = new Student("Коля",17,true);
        expectedEntityNewObject = new Student("Коля",17,true);
        expectedLengthAdd = initialLength + 1;


        //FILTER SETUP
        filterManager = new EntityManager<>();
        entity1 = new Student("Ann",20,true);
        entity1_5 = new Student("Ann",21,true);
        entity2 = new Student("Anna",25,false);
        entity3 = new Student("Sam",27,true);
        entity4 = new Student("Dario",33,false);
        entity5 = new Student("Ilya",34,false);
        entity6 = new Student("Anna",34,false);
        entity7 = new Student("Stas",44,true);

        filterManager.add(entity1);
        filterManager.add(entity1_5);
        filterManager.add(entity2);
        filterManager.add(entity3);
        filterManager.add(entity4);
        filterManager.add(entity5);
        filterManager.add(entity6);
        filterManager.add(entity7);


    }

     /*
        добавить элемент:
        -ожидание 1: он содержится в финальном списке
        -ожидание 2: то, что было добавлено равно тому, что мы передали
        -ожидание 3: добавлен 1 элемент
         */


     //Ожидание 1
    @Test
    void addTest_ManagerContainsAddedEntity(){
        manager.add(expectedEntity);

        assertTrue(manager.getAll().contains(expectedEntity));
    }
    //Ожидание 2
    @Test
    void addTest_ManagerContainsExactlyAddedEntityLikeObject(){
        manager.add(expectedEntity);
        actualEntity = manager.getAll().getFirst();

        //сравнение как объект
        assertEquals(expectedEntityNewObject, actualEntity); //тут тестируем,
        // что разработчик переопределил equals() корректно - разработчик этого не сделал!

    }
    //Также ожидание 2
    @Test
    void addTest_ManagerContainsExactlyAddedEntityByFieldsValue(){
        manager.add(expectedEntity);
        actualEntity = manager.getAll().getFirst();

        //сравнение по полям
        assertEquals(expectedEntity.getAge(),actualEntity.getAge());
        assertEquals(expectedEntity.getName(),actualEntity.getName());
        assertEquals(expectedEntity.getIsActive(),actualEntity.getIsActive());
    }
    //Ожидание 3
    @Test
    void addTest_ManagerWasAddedExactlyOneEntity(){
        manager.add(expectedEntity);

        assertEquals(expectedLengthAdd,manager.getAll().size());
    }
    @Test
    void addTest_NotEmptyManager(){
        manager.add(expectedEntity);
        manager.add(expectedEntity);
        assertEquals(2,manager.getAll().size());

    }

    @Test
    void removeTest_ManagerNotContainsRemovedEntity(){
        manager.add(expectedEntity);
        manager.remove(expectedEntity);
       assertFalse(manager.getAll().contains(expectedEntity));
    }
    @Test
    void removeTest_ManagerWasRemovedExactlyOneEntity(){
        manager.add(expectedEntity);
        assertTrue(manager.remove(expectedEntity));
        assertEquals(initialLength,manager.getAll().size());

    }
    @Test
    void removeTest_AbsentEntity(){
        assertFalse(manager.remove(expectedEntity));
        assertEquals(initialLength,manager.getAll().size());

    }
    @Test
    void testFilterByAge(){
        List<Entity> actualList = filterManager.filterByAge(21,33);
        assertEquals(List.of(entity1_5,entity2,entity3,entity4),actualList);

    }
    @Test
    void testFilterByName(){
        List<Entity> actualList = filterManager.filterByName("Anna");
        assertEquals(List.of(entity2,entity6),actualList);
    }
    @Test
    void testFilterByIsActive_True(){
        List<Entity> actualList = filterManager.filterByIsActive(true);
        assertEquals(List.of(entity1,entity1_5,entity3,entity7),actualList);
    }
    @Test
    void testFilterByIsActive_False(){
        List<Entity> actualList = filterManager.filterByIsActive(false);
        assertEquals(List.of(entity2,entity4,entity5,entity6),actualList);
    }
    @Test
    void addTest_Multithread() throws InterruptedException {
        Runnable r1 = () ->  manager.add(expectedEntity);
        Runnable r2 = () ->  manager.add(expectedEntity);

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        assertEquals(2,manager.getAll().size());
        assertEquals(List.of(expectedEntity,expectedEntity),manager.getAll());



    }


}
