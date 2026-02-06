package com.practice.java.concurrency.synchronize;

public class MixedSynchronization {

    /**
     * Even though these methods belong to the same class they are not synchronized on the same monitor
     * 2 diff threads can call both these methods at the same time
     */
    //static var
    public static Object staticObject = null;

    //synchronized on the MixedSynchronization class obj
    public static synchronized void setStaticObject(Object obj){
        staticObject = obj;
    }

    //instance field
    public Object instanceObject = null;
    //synchronized on that particular object that is calling this method
    public synchronized void setInstanceObject(Object obj){
        this.instanceObject = obj;
    }

}
