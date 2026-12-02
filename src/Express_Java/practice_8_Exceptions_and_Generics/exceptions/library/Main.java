package Express_Java.practice_8_Exceptions_and_Generics.exceptions.library;

import Express_Java.practice_8_Exceptions_and_Generics.exceptions.library.exceptions.BookNotFoundException;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("1994", "Оруелл"));
        library.addBook(new Book("Мартин Иден", "Лондон"));
        library.addBook(new Book("Онегин", "Пушкин"));
        // library.addBook(new Book("Онегин", "Пушкин"));

        try {
            library.findBook("344");
        } catch (BookNotFoundException e) {
            System.out.println("Поймали исключение!!!");
        }
    }
}