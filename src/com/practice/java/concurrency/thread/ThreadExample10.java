package com.practice.java.concurrency.thread;

//Thread Dependency - We can make a thread to get blocked or wait until the dependent thread completes execution
public class ThreadExample10 {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            for(int i=0;i<10;i++){
                sleep(1000);
                System.out.println(i+ " ... ");
                }
        };
        Thread thread = new Thread(runnable);
        //this will make thread to terminate as soon as main terminates
        thread.setDaemon(true);
        thread.start();
        /**
         * It’s a classic "race condition" between your main thread and your daemon thread.
         * The short answer is: It actually is terminating, but the timing is tight enough that you're seeing at least one iteration of the loop before the JVM shuts down.
         */

        /**
         * We can make main thread wait using .join
         * main thread calls this thread.join on this other Thread(thread) and main gets blocked until thread is terminated --> the run method has been exited
         */
        try{
            thread.join();
        }catch (InterruptedException ex){
            ex.printStackTrace();
        }

    }

    public static void sleep(int millis){
        try {
            Thread.sleep(1000);
        }catch (InterruptedException ex){
            ex.printStackTrace();
        }
    }
}
