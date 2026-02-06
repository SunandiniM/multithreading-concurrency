package com.practice.java.concurrency.synchronize;

public class SyncCounter {
    private int counter = 0;

    public synchronized void incCounter(){
        this.counter++;
    }

    public synchronized int getCounter(){
        return this.counter;
    }
}
