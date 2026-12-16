package ComplexTasks.Task3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class GradeServiceTest {
    GradeService<Integer> gradeService;


    @BeforeEach
    void setup(){
        gradeService = new GradeService<>();

    }

    @Test
    void addValidGrade(){
        StudentGrade<Integer> grade = new StudentGrade<>(5,"Student1","Java");
        gradeService.addGrade(grade);
        assertEquals(5,gradeService.averageGrade("Java"),1e-9);
    }
    @Test
    void addNegativeGrade(){
        StudentGrade<Integer> grade = new StudentGrade<>(-5,"Student1","Java");
        InvalidGradeException ex = assertThrows(InvalidGradeException.class,() ->gradeService.addGrade(grade));
        assertTrue(ex.getMessage().contains("negative"));
    }
    @Test
    void addNullObject(){
        InvalidGradeException ex = assertThrows(InvalidGradeException.class,() -> gradeService.addGrade(null));
        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    void addNullGrade(){
        StudentGrade<Integer> grade = new StudentGrade<>(null,"Student1","JAVA");
        InvalidGradeException ex = assertThrows(InvalidGradeException.class,() -> gradeService.addGrade(grade));
        assertTrue(ex.getMessage().contains("null"));
    }

    @Test
    void averageOneSubjectAmongFew(){
        StudentGrade<Integer> grade1 = new StudentGrade<>(1,"Student1","Java");
        StudentGrade<Integer> grade2 = new StudentGrade<>(4,"Student1","Java");
        StudentGrade<Integer> grade3 = new StudentGrade<>(4,"Student1","Python");
        StudentGrade<Integer> grade4 = new StudentGrade<>(4,"Student1","Python");
        gradeService.addGrade(grade1);
        gradeService.addGrade(grade2);
        gradeService.addGrade(grade3);
        gradeService.addGrade(grade4);
        assertEquals(2.5,gradeService.averageGrade("Java"),1e-9);
    }
    @Test
    void averageOnlyOneSubject(){
        StudentGrade<Integer> grade1 = new StudentGrade<>(1,"Student1","Java");
        StudentGrade<Integer> grade2 = new StudentGrade<>(4,"Student2","Java");
        StudentGrade<Integer> grade3 = new StudentGrade<>(6,"Student3","Java");
        gradeService.addGrade(grade1);
        gradeService.addGrade(grade2);
        gradeService.addGrade(grade3);
        assertEquals(11.0/3.0,gradeService.averageGrade("Java"),1e-9);
    }
    @Test
    void averageEmptyService(){
        assertEquals(0.0,gradeService.averageGrade("Java"));
    }
    @Test
    void averageAbsentSubject(){
        StudentGrade<Integer> grade = new StudentGrade<>(5,"Student1","Math");
        gradeService.addGrade(grade);
        assertEquals(0.0,gradeService.averageGrade("Java"),1e-9);
    }
    @Test
    void averageForDoubleGrades(){
        GradeService<Double> doubleService = new GradeService<>();
        StudentGrade<Double> grade1 = new StudentGrade<>(5.0,"Student1","Math");
        StudentGrade<Double> grade2 = new StudentGrade<>(3.0,"Student1","Math");
        StudentGrade<Double> grade3 = new StudentGrade<>(11.0,"Student1","Math");
        StudentGrade<Double> grade4 = new StudentGrade<>(11.0,"Student1","Python");
        doubleService.addGrade(grade1);
        doubleService.addGrade(grade2);
        doubleService.addGrade(grade3);
        doubleService.addGrade(grade4);
        assertEquals(19.0 / 3,doubleService.averageGrade("Math"),1e-9);
    }
    @Test
    void multithread() throws InterruptedException {
        GradeService<Double> doubleService = new GradeService<>();
        StudentGrade<Double> grade1 = new StudentGrade<>(5.0,"Student1","Math");
        StudentGrade<Double> grade2 = new StudentGrade<>(3.0,"Student1","Math");
        StudentGrade<Double> grade3 = new StudentGrade<>(11.0,"Student1","Math");
        StudentGrade<Double> grade4 = new StudentGrade<>(11.0,"Student1","Math");
        Runnable r1 = () -> {
            doubleService.addGrade(grade1);
            doubleService.addGrade(grade2);
        };
        Runnable r2 = () -> {
            doubleService.addGrade(grade3);
            doubleService.addGrade(grade4);
        };
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        assertEquals(30.0 / 4.0, doubleService.averageGrade("math"),1e-9);
    }

}
