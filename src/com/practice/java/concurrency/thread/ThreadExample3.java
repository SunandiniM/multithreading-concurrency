package com.practice.java.concurrency.thread;

public class ThreadExample3 {

    public static class MyRunnable implements Runnable{

        @Override
        public void run(){
            System.out.println("Thread running");
            System.out.println("Thread finished execution");
        }
    }

    public static void main(String[] args) {
        //create thread obj with runnable instance
        Thread myThread = new Thread(new MyRunnable());

        //creates new thread and executes in new thread
        //It requests the Java Virtual Machine (JVM) to create a new, separate thread
        // of execution and then calls the run() method in that newly created thread,
        // allowing for concurrent execution (multithreading).
        myThread.start();

        // .run() will not create a new thread of execution; the code will run in the current thread.
        //myThread.run()

    }
}
