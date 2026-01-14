package org.example.volatileClassExample;

public class VolatileFlagExample {

    private static volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            System.out.println("Worker thread start");
            while (running) {
                int x = 0;
                for (int i = 0; i <= 1000; i++) {
                    x++;
                }
            }
            System.out.println("Worker thread end");
        });

        worker.start();

        Thread.sleep(2000);
        System.out.println("Main: request to stop working");
        running = false;

        worker.join();
        System.out.println("Main: finished working");
    }

}
