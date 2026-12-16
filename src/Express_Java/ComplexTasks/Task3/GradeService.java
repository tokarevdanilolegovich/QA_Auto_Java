package ComplexTasks.Task3;

import java.util.*;

public class GradeService<T extends Number> {
    private List<StudentGrade<T>> grades = new ArrayList<>();

    public synchronized  void addGrade(StudentGrade<T> grade) throws InvalidGradeException{
        if(grade == null||grade.getGrade()==null){
            throw new InvalidGradeException("Grade can't be null");
        }
        if(grade.getGrade().doubleValue()<0){
            throw new InvalidGradeException("Grade can't be negative");
        }
        grades.add(grade);
    }
    public synchronized double averageGrade(String subject){
        return grades.stream()
                .filter(grade ->grade.getSubject().equalsIgnoreCase(subject))
                .mapToDouble(grade -> grade.getGrade().doubleValue())
                .average()
                .orElse(0.0);

    }

}
