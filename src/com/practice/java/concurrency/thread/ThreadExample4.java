package com.practice.java.concurrency.thread;

public class ThreadExample4 {

    public static void main(String[] args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Thread starts");
                System.out.println("Thread finishes");
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
    }
}
