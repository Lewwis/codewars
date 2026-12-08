package org.onlywar.javastuff;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

@AllArgsConstructor
@NoArgsConstructor
public class Task implements Runnable{

    final int MIN = 100;
    final int MAX = 1000;

    private CyclicBarrier barrier;

    @Override
    public void run() {
        System.out.println("--I'm inside Task class implementing Runnable");
        long waitTime = (long) ((Math.random() * (MAX - MIN)) + MIN);
        Date startTime = new Date();
        String name = Thread.currentThread().getName();

        try {

            System.out.println("Thread: " + name);
            if (barrier != null) barrier.await();
            Thread.sleep(waitTime);
            System.out.println("Releasing thread: " + name);
        } catch (InterruptedException | BrokenBarrierException e) {
            throw new RuntimeException(e);
        }

        Date endTime = new Date();

        System.out.println("Time passed for thread: " + name + " " + (endTime.getTime() - startTime.getTime()));
    }
}
