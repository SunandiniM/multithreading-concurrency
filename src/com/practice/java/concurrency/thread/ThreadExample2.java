package com.practice.java.concurrency.thread;

/**There are 4 diff ways to specify what code a thread should run
 * 1 - Extend thread class and override run method
 * 2 - Create a class and implement Runnable Interface and then pass an instance
 * of this runnable to the constructor of a thread. When that thread is started it will execute the
 * run method of the runnable impl
 * 3 - Create an anonymous impl of runnable interface (similar to 2)
 * // Implement runnable interface as an anonymous class
 *
 * 4 - Create lambda exp which impls runnable interface
 */
public class ThreadExample2 {

    //1 - create subclass of Thread class and override run method
    public static class MyThread extends Thread{

        @Override
        public void run(){
            System.out.println("MyThread started running");
            System.out.println("MyThread finished");
        }
    }

    public static void main(String[] args) {
        //create this myThread in main method
        MyThread myThread = new MyThread();
        //when this thread is started it executes the run method
        myThread.start();
    }

}
