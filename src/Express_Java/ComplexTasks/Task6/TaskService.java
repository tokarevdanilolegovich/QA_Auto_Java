package ComplexTasks.Task6;

import java.util.*;

public class TaskService <T>{
    List<Task<T>> tasks = new ArrayList<>();
    public synchronized boolean addTask(Task<T> task){
        if(tasks.stream().anyMatch(existing -> existing.getId().equals(task.getId()))){
            System.err.println("There is already such taskID ");
            return false;
        }
        else if(tasks.stream().noneMatch(existing -> existing.getId().equals(task.getId()))){
            tasks.add(task);
            return true;
        }
        return false;
    }
    public synchronized void removeTask(T id){
        tasks.removeIf(task -> task.getId().equals(id));
    }
    public synchronized List<Task<T>> filterByStatusAndPriority(String status,String priority){
        return tasks.stream()
                .filter(task -> task.getStatus().equals(status))
                .filter(task -> task.getPriority().equals(priority))
                .toList();
    }
    public synchronized List<Task<T>> sortByDate(){
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDate))
                .toList();
    }

}
