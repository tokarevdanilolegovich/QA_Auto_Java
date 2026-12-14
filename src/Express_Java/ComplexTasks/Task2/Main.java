package ComplexTasks.Task2;

import java.util.*;

public class Main {
    public static void main(String[] args){
        User user1 = new User("Anil",25,"twt@@gmail.com");
        UserValidator validator = new UserValidator();
        validator.validateUser(user1);
    }

}
