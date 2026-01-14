package org.example.counter;

import java.util.concurrent.atomic.AtomicInteger;

public class SimpleCounter {
    private final AtomicInteger counter;
    private final Object object = new Object();

    public SimpleCounter() {
        this.counter = new AtomicInteger();
    }

    public void increment() {
        synchronized (object) { counter.incrementAndGet();
        }

    }
    public AtomicInteger getCounter() {
        return counter;
    }
}
