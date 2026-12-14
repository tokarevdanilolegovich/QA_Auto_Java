package ComplexTasks.Task3;

import java.util.*;

public class GradeService<T extends Number> {
    List<StudentGrade<T>> grades = new ArrayList<>();

    public synchronized  void addGrade(StudentGrade<T> grade) throws InvalidGradeException{
        if(grade.getGrade().doubleValue()<0){
            throw new InvalidGradeException("Grade can't be negative");
        }
        grades.add(grade);
    }
    public synchronized double averageGrade(){
        return grades.stream()
                .mapToDouble(grade -> grade.getGrade().doubleValue())
                .average()
                .orElse(0.0);

    }

}
