package org.example.counter;

import java.util.concurrent.atomic.AtomicInteger;

public class PairCounter {

    private  final AtomicInteger counterA =new AtomicInteger(0);
    private final AtomicInteger counterB =new AtomicInteger(0);

public synchronized void incrementBoth(){
        counterA.incrementAndGet();
        counterB.incrementAndGet();
}

public int getA(){
    return counterA.get();
}
public int getB(){
    return counterB.get();
}

    public static void main(String[] args) throws InterruptedException {
        PairCounter counter = new PairCounter();

        Thread t1 = new Thread(() ->{
            for (int i=0;i<1000;i++){
                counter.incrementBoth();
            }
        });

        Thread t2 = new Thread(() ->{
            for (int i=0;i<1000;i++){
                counter.incrementBoth();
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("A ="+counter.getA());
        System.out.println("B ="+counter.getB());
    }

}
