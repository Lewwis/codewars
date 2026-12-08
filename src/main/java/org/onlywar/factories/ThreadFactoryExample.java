package org.onlywar.factories;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadFactory;

public class ThreadFactoryExample implements ThreadFactory {

    private int threadId;
    private String name;

    public ThreadFactoryExample(String name) {
        threadId = 1;
        this.name = name;
    }


    @Override
    public Thread newThread(Runnable r) {
        System.out.println("Creating a thread with the Thread Factory");
        Thread t = new Thread(r, name + "-" + threadId);
        threadId++;
        return t;
    }
}
