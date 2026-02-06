package com.practice.java.concurrency.synchronize;

public class SyncCounterMain {
    public static void main(String[] args){
        SyncCounter syncCounter = new SyncCounter();

        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    syncCounter.incCounter();
                }
                System.out.println(syncCounter.getCounter());
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    syncCounter.incCounter();
                }
                System.out.println(syncCounter.getCounter());
            }
        });

        thread1.start();
        thread2.start();
    }

}
