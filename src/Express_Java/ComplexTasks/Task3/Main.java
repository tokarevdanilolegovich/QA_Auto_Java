package ComplexTasks.Task3;

import java.util.*;

public class Main {
    public static void main(String[] args){
        StudentGrade<Double> grade = new StudentGrade<>(5.0,"Danil","Java");
        StudentGrade<Double> grade1 = new StudentGrade<>(3.0,"Sergo","Java");
        GradeService<Double> service = new GradeService<>();
        service.addGrade(grade);
        service.addGrade(grade1);
        System.out.println(grade.getGrade());
        System.out.println(service.averageGrade("Java"));
    }
}
