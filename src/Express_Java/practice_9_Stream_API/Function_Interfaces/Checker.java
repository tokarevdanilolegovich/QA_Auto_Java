package Express_Java.practice_9_Stream_API.Function_Interfaces;


@FunctionalInterface
public interface Checker {
    //1. Интерфейс проверяет удовлетворяет ли число условию
    //2. Метод по умолчанию печатает число,если оно проходит проверку

    boolean check(int number);

    default void printIfValid(int number){
        if(check(number)){
            System.out.println(number);
        }
    }
}
