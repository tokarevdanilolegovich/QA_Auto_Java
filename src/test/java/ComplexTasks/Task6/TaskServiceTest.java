package ComplexTasks.Task6;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {
    Task<Integer> task1;
    Task<Integer> task2;
    Task<Integer> task3;
    TaskService<Integer> service;

    @BeforeEach
    void setup(){
        task1 = new Task<>(1, "Open", "High", LocalDate.of(2026, 1, 1));
        task2 = new Task<>(2, "Open", "Low", LocalDate.of(2026, 1, 3));
        task3 = new Task<>(3, "Closed", "High", LocalDate.of(2026, 1, 2));
        service = new TaskService<>();
    }
    @Test
    void addNewTask(){
        service.addTask(task1);
        assertEquals(1,service.sortByDate().size());
    }
    @Test
    void addNewTaskWIthExistingId(){
        service.addTask(task1);
        Task<Integer> task4 = new Task<>(1, "Closed", "High", LocalDate.of(2021, 1, 1));
        service.addTask(task4);
        assertEquals(1,service.sortByDate().size());
    }
    @Test
    void removeTaskByExistingId(){
        service.addTask(task1);
        service.removeTask(1);
        assertEquals(0,service.sortByDate().size());
    }
    @Test
    void removeTaskByNotExistingId(){
        service.addTask(task1);

        service.removeTask(10);
        assertEquals(1,service.sortByDate().size());

    }
    @Test
    void testFilterByStatusAndPriority(){
        service.addTask(task1);
        service.addTask(task2);
        service.addTask(task3);
        assertEquals(List.of(task1),service.filterByStatusAndPriority("Open","High"));

    }
    @Test
    void testFilterByStatusAndPriorityExactPair(){
        service.addTask(task1);
        service.addTask(task2);
        service.addTask(task3);
        assertEquals(List.of(task2),service.filterByStatusAndPriority("Open","Low"));
    }
    @Test
    void testSortByDate(){
        service.addTask(task1);
        service.addTask(task2);
        service.addTask(task3);
        assertEquals(List.of(task1,task3,task2),service.sortByDate());

    }
    @Test
    void testSortByDateWithOneTask(){
        service.addTask(task1);
        assertEquals(List.of(task1),service.sortByDate());

    }
    @Test
    void testSortByDateWithZeroTask(){
        assertEquals(List.of(),service.sortByDate());

    }
}
