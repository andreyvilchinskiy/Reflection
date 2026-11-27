package kt1;
//Рефакторинг анонимного класса
public class DataProcessor {

    public void process() {
        Thread t = new Thread(() -> System.out.println("Processing in background..."));
        t.start();
    }
}