package com.practice.java.concurrency.synchronize;

public class SynchronizedExchangerMain  {

    public static void main(String[] args) {

        SynchronizedExchanger synchronizedExchanger = new SynchronizedExchanger();

        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<1000;i++){
                    synchronizedExchanger.setObject(i);
                }
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<1000;i++){
                    System.out.println( synchronizedExchanger.getObject());
                }
            }
        });

        /**
         * They can't get access to sync blocks at the same time but we never know the scheduling order of the threads
         */
        thread1.start();
        thread2.start();
    }
}
