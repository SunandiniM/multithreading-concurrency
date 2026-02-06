package com.practice.java.concurrency.thread;

public class ThreadExample {

    //main method is executed by a thread when the JVM starts the application - T1
    public static void main(String[] args){

        //This will create another thread - T2 and this will run at same time with T1 (we have 2 threads now)
        // but T2 will start and then stop immediately as it doesn't have any instructions to execute
        Thread thread = new Thread();
        thread.start();
    }

}
