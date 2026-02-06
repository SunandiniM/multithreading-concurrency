package com.practice.java.concurrency.synchronize;

public class SharedMonitorObjectMain {
    public static void main(String[] args) {

        Object monitor1 = new Object();

        SharedMonitorObject sharedMonitorObject1 = new SharedMonitorObject(monitor1);

        SharedMonitorObject sharedMonitorObject2 = new SharedMonitorObject(monitor1);

        /**
         * These calls are shared across same monitor1 so if 2 threads try to access the
         * method counter one of the thread will be blocked as monitor is shared
         *
         * same monitor
         */
        sharedMonitorObject1.counter();
        sharedMonitorObject2.counter();

        Object monitor2 = new Object();

        SharedMonitorObject sharedMonitorObject3 = new SharedMonitorObject(monitor2);
        /**
         * Since this is diff obj this won't block other threads to call inc counter
         *
         * diff monitor
         */
        sharedMonitorObject3.counter();

    }
}
