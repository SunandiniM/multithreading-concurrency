package com.practice.java.concurrency.thread;

public class ThreadExample5 {

    public static void main(String[] args) {

        /**
         * you didn’t explicitly write a run() method, but it still exists.
         * This lambda expression is the implementation of Runnable.run() - Java rewrites this for you.
         * Runnable runnable = new Runnable() {
         *     @Override
         *     public void run() {
         *         System.out.println("Lambda Thread Start");
         *         System.out.println("Lambda Thread Finish");
         *     }
         * };
         * runnable is a functional interface
         */
        Runnable runnable = () -> {
            System.out.println("Lambda Thread Start");
            System.out.println("Lambda Thread Finish");
        };

        Thread thread = new Thread(runnable);
        thread.start();
    }
}
