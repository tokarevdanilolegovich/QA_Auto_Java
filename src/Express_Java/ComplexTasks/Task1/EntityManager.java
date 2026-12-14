package ComplexTasks.Task1;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class EntityManager<T extends Entity> {
    private CopyOnWriteArrayList<T> entities = new CopyOnWriteArrayList<>();

    public void add(T entity){
        entities.add(entity);
    }
    public boolean remove(T entity){
        return entities.remove(entity); //перепроверить false
    }
    public List<T> getAll(){
        return List.copyOf(entities);
    }

    public  List<T> filterByAge(int min,int max){
        return entities.stream()
                .filter(entity -> entity.getAge() >= min && entity.getAge() <= max )
                .toList();
    }

    public List<T> filterByName(String name){
         return entities.stream()
                 .filter(entity -> entity.getName().equals(name))
                 .toList();
    }

    public List<T> filterByIsActive(boolean isActive){
        if(isActive){
            return entities.stream()
                    .filter(entity -> entity.getIsActive())
                    .toList();
        }
        else{
            return entities.stream()
                    .filter(entity -> !entity.getIsActive())
                    .toList();
        }
    }

}
