package kt1;

import java.util.concurrent.atomic.AtomicInteger;

// Анонимный класс с состоянием + переопределение нескольких методов
public class AnonymousClassExample {

    public Runnable createCounterTask() {
        AtomicInteger counter = new AtomicInteger();


        return new Runnable() {
            private int localCounter = 0;

            @Override
            public void run() {
                System.out.println("local=" + (++localCounter) + ", shared=" + counter.incrementAndGet());
            }

            @Override
            public String toString() {
                return "CounterTask{local=" + localCounter + "}";
            }
        };
    }
}