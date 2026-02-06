package com.practice.java.concurrency.synchronize;

public class SharedMonitorObject {
    private Object monitor = null;
    private int counter = 0;
    public SharedMonitorObject(Object monitor){
        if(monitor==null){
            throw new IllegalArgumentException("Monitor can't be null");
        }
        this.monitor = monitor;
    }

    public void counter(){
        synchronized (this.monitor){
            this.counter++;
        }
    }
}
