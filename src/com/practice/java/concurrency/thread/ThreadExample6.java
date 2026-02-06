package com.practice.java.concurrency.thread;

public class ThreadExample6 {

    public static void main(String[] args) {
        /**
         * It is possible for runnable to get the reference to the thread that is currently
         * executing the runnable
         * reference through - Thread.currentThread();
         */
        Runnable runnable = () -> {
            Thread t = Thread.currentThread();
            System.out.println("Thread is = "+ t);
            String threadName = Thread.currentThread().getName();
            System.out.println("Thread name is = "+ threadName);
        };

        // Passing custom name for the thread
        Thread mythread = new Thread(runnable, "Captain America");
        mythread.start();

        Thread mythread2 = new Thread(runnable, "Iron Man");
        mythread2.start();

        // We have no gurantee in which order the CPUs/OS is switching between these 2 runnables and executing them
    }
}
