package com.practice.java.concurrency.synchronize;

/**
 * Java Synchronized blocks are re-entrant → A thread that already holds the
 * lock on the monitor object in a sync block is allowed to enter a new sync
 * block which is sync on the same monitor obj
 */
public class Reentrance {
        private int counter = 0;

        public synchronized void inc(){
            this.counter++;
        }

    /**
     *     If thread enters here and since its sync and the monitor is "this"
     *     and inc() is also sync on same obj, the thread can actually enter inc and execute
     */
        public synchronized int incCounter(){
            inc();
            return this.counter++;
        }

}
