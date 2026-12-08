package org.onlywar.javastuff;

import java.util.Date;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockTest {
    private static final ReentrantLock lock = new ReentrantLock();

    public static void doSomeTask() {
        lock.lock();
        try {
            Thread.sleep(1000L);
            System.out.println("I'm doing something with thread " + Thread.currentThread().getName() + " at " + new Date().getTime());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }
}
