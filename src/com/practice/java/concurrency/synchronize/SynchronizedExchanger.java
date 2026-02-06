package com.practice.java.concurrency.synchronize;

/**
 * sync block is a block of java code that can only be executed by 1 thread at a time
 *
 * only 1 thread can exec a sync block that also means if there are 2 diff blocks of sync a thread can at a time only execute 1 block of sync code
 *
 * can create a sync block inside of a method
 */

public class SynchronizedExchanger {

    public Object object = null;

    public synchronized void setObject(Object obj){
        this.object = obj;
    }

    public synchronized Object getObject(){
        return this.object;
    }

    public void setObj(Object obj){
        /**
         * The obj specified inside the sync block is called monitor obj --> this is the monitor obj
         * Monitor objs are those objs on which these methods are synchronized
         */
        synchronized (this){
            this.object = obj;
        }
    }

    public Object getObj(){
        synchronized (this){
            return this.object;
        }
    }
}
