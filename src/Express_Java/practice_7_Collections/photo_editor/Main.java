package Express_Java.practice_7_Collections.photo_editor;

public class Main {
    public static void main(String[] args){
        PhotoEditor photoEditor = new PhotoEditor();

        photoEditor.addNewAction("Корректировка глаз");
        photoEditor.addNewAction("Корректировка ушей");
        photoEditor.addNewAction("Корректировка носа");
        photoEditor.addNewAction("Корректировка тела");

        photoEditor.printAction();

        photoEditor.undoLastAction();

        photoEditor.printAction();
    }
}
