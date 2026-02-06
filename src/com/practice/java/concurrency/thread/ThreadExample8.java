package com.practice.java.concurrency.thread;

//Implementing a runnable that can be stopped
public class ThreadExample8 {
    //If methods are declared synchronized that means only one thread can
    // call requestStop OR isStopRequested at the same time within the same StoppableRunnable Interface

    //If 2 threads are calling requestStop and isStopRequested on 2 diff StoppableRunnable instances
    // at same time that is possible

    public static class StoppableRunnable implements Runnable{

        public boolean stopRequested = false;

        //synchronized
        public synchronized void stopRequest(){
            this.stopRequested = true;
        }

        //synchronized
        public synchronized boolean isStopRequested(){
            return this.stopRequested;
        }

        public void sleep(int sec){
            try{
                Thread.sleep(sec);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }

        @Override
        public void run() {
            System.out.println("stoppableRunnable running");
            //As long as isStopRequested has been called yet, this stoppableRunnable thread will keep running
            while(!isStopRequested()){
                System.out.println("...");
                sleep(1000);
            }
            System.out.println("stoppableRunnable stopped");
        }

        public static void main(String[] args) {

            StoppableRunnable stoppableRunnable = new StoppableRunnable();
            Thread t = new Thread(stoppableRunnable, "stoppableRunnable");
            //this is stoppableRunnable thread and above class is also run by stoppableRunnable thread
            t.start();

            //This is main thread
            try{
                Thread.sleep(5000);
            }catch (InterruptedException ex){
                ex.printStackTrace();
            }

            System.out.println("requesting stop");
            // this stop is called on the runnable not on the thread
            stoppableRunnable.stopRequest();
            System.out.println("thread stopped");

        }

    }
}
