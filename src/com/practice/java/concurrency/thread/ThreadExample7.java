package com.practice.java.concurrency.thread;

public class ThreadExample7 {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " is executing");

            try{
                Thread.sleep(3000);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
            System.out.println(threadName + " has stopped");
        };

        Thread thread = new Thread(runnable);
        thread.start();

    }
}
