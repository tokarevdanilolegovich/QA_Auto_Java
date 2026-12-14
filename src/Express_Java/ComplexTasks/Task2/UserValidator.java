package ComplexTasks.Task2;

import java.util.*;

public class UserValidator {
    private static  boolean validationEnabled = true;
//    public void validateUser_OLD_VERSION(User user) throws InvalidUserException{
//        boolean isValid;
//        if(validationEnabled){
//            isValid = user.getName()!=null
//                    && !user.getName().isEmpty()
//                    && Character.isUpperCase(user.getName().charAt(0))
//                    && user.getAge()>=18 && user.getAge()<=100
//                    && user.getEmail()!=null
//                    && user.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");
//            if(isValid){
//                System.out.println("User is valid");
//            }
//            if(!isValid){
//                throw new InvalidUserException("Invalid user") ;
//            }
//        }
//        else{
//            System.out.println("Validation is disabled");
//        }
//    }
    public void setValidationEnabled(boolean flag){
        this.validationEnabled = flag;
    }

    public  boolean validateUser(User user) throws InvalidUserException{
        if(!validationEnabled){
            System.out.println("Validation is disabled");
            return true;
        }
        if(user.getName()==null||user.getName().isEmpty()||!Character.isUpperCase(user.getName().charAt(0))){
            String message = "Invalid name: Name must be non-empty and start with Capital letter";
            throw new InvalidUserException(message);
        }
        if(user.getAge()<18 || user.getAge()>100){
            String message = "Invalid age: Age must be between 18 and 100";

            throw new InvalidUserException(message);
        }
        if(user.getEmail()==null||!user.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")){
            String message = "Invalid email";

            throw new InvalidUserException(message);
        }
        String message = "User is valid";
        System.out.println(message);
        return true;

    }
}
