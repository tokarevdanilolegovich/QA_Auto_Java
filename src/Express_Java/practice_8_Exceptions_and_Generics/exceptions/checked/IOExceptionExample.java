package Express_Java.practice_8_Exceptions_and_Generics.exceptions.checked;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class IOExceptionExample {
    public static void main(String[] args){
        BufferedReader reader = null;
        try{
            reader = new BufferedReader(new FileReader("example.txt"));
            String line = null;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        } catch(IOException e){
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        } finally{
            try{
                if (reader != null){
                    reader.close();
                }
            }catch (IOException e){
                System.out.println("Ошибка при закрытии файла: " + e.getMessage());
            }
        }
    }
}
