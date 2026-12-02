package Express_Java.practice_10_Multithreads.practice10_1;

public class T1 {
    public static void main(String[] args) throws Exception{
        Thread t = new Thread(() -> System.out.println(Thread.currentThread().getName() + ": child"));
        t.run(); //пока нет команды start, команда run() продолжает исполнение в том же потоке,в потоке main,
        //значит ,будет распечатано здесь main: child
        t.start(); //стартуем новый поток - исполняется new thread + run
        //будет распечатано Thread-0: child
        t.join();//дожидаемся завершения всех потоков
        System.out.println(Thread.currentThread().getName() + ": main");
        //так как дождались завершения потоков,мы остаёмся в главном потоке
        //распечатается main: main
    }
}
