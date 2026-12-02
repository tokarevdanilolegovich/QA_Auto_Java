package Express_Java.practice_7_Collections.contact_book;

import java.util.HashMap;

public class ContactBook {
    //ключ - значение (имя - телефон)
    private HashMap<String, Integer> contacts;

    public ContactBook(){
        this.contacts = new HashMap<>();
    }

    //Добавить контакт
    public void addContact(String name, Integer phone){
        contacts.put(name, phone);
    }

    //возможность поиска контакта по имени
    public Integer getPhone(String name){
        return contacts.get(name);
    }
    //обновление телефона по имени
    public void updatePhone(String name, Integer updatedPhone){
        contacts.put(name, updatedPhone);
    }

    public void printContacts(){
        System.out.println("Все контакты: ");
        contacts.forEach(
                (name, phone) -> {
                    System.out.println("Имя " + name + ", телефон " + phone);
                }
        );
        System.out.println();
    }

}
