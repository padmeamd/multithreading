package org.example.counter;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Thread> threads = new ArrayList<>();

        var counter = new SimpleCounter();

        for (int i = 0; i < 5; i++) {
            Thread thread = new MyThread(counter, i);
            thread.start();
            threads.add(thread);
        }
        System.out.println("for is done");
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {}
        }
        System.out.println("Counter= " + counter.getCounter());
    }
}
