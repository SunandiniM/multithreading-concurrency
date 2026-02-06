package com.practice.java.concurrency.thread;

public class ThreadExample9 {

    public static void main(String[] args) {
        Runnable runnable = () ->{
            while (true){
                System.out.println("---");
                sleep(1000);
            }
        };

        Thread thread = new Thread(runnable);
        //if we set a thread deamon it will also get terminated when the main or other all non-deamon gets terminated
        thread.setDaemon(true);
        thread.start();
        sleep(4002);
        //main thread stops at this point
        //since runnable is in while(true it keeps executing until stopped explicitly) and does JVM
    }

    public static void sleep(int millis){
        try{
            Thread.sleep(millis);
        }catch (InterruptedException ex){
            ex.printStackTrace();
        }
    }
}
