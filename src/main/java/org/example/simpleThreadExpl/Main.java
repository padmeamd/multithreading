package org.example.simpleThreadExpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
//MyThread thread1 = new MyThread(1);
//thread1.start();
//MyThread thread2 = new MyThread(2);
//thread2.start();

//        for (int i = 0; i < 5; i++) {
//            var thread = new MyThread(i);
//            thread.start();
//        }

        for (int i = 0; i < 5; i++) {
//            var runnable = new MyRunnableThread(i);
//            var thread = new Thread(runnable);
            var thread = new Thread(() -> {
                System.out.println(Thread.currentThread().getName());
            });

            thread.start();
            thread.join();
        }
    }
}