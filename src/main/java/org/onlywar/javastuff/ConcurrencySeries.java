package org.onlywar.javastuff;

import lombok.SneakyThrows;
import org.onlywar.factories.ThreadFactoryExample;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static java.util.concurrent.Executors.newSingleThreadExecutor;

public class ConcurrencySeries {

    static final long WAIT_TIME = 5000L;

    static volatile int i = 0;
    static volatile AtomicInteger ai = new AtomicInteger(0);
    static int j = 0;

    static ExecutorService executor = newSingleThreadExecutor();
    static ThreadFactoryExample tf = new ThreadFactoryExample("TEST");

    public static void executorTest() {
        Executor executor = new Invoker();
        executor.execute( () -> {
            System.out.println("----Executing executor");
        });
    }

    public static void runnableTest() {
        Task task = new Task();
        task.run();
    }

    public static void executorServiceTest() {
        executor.submit( () -> {
            System.out.println("We are inside an Executor Service");
            new Task().run();
        });
    }

    @SneakyThrows
    public static void futureTest() {
        ExecutorService executorFuture = newSingleThreadExecutor();

        Future<String> futureResponse = executorFuture.submit( () -> {
            Thread.sleep(WAIT_TIME);
            executor.shutdown();
            executor.awaitTermination(WAIT_TIME, TimeUnit.MILLISECONDS);
            return "I'm from the future, this is a response! ... I'm also closing the executor service test...";
        });
        executorFuture.shutdown();
        executorFuture.awaitTermination(WAIT_TIME, TimeUnit.MILLISECONDS);

        System.out.println(futureResponse.get());
    }

    public static void cyclicBarrierTest() {
        CyclicBarrier cyclicBarrier = new CyclicBarrier(3, ()-> {
            System.out.println("Inside Cyclic Battier");
        });

        Thread t1 = tf.newThread(new Task(cyclicBarrier));
        Thread t2 = tf.newThread(new Task(cyclicBarrier));
        Thread t3 = tf.newThread(new Task(cyclicBarrier));

        if (!cyclicBarrier.isBroken()){
            t1.start();
            t2.start();
            t3.start();
        }
    }

    public static void volatileTest_1() {
        Runnable r = () -> {
            System.out.println("Testing volatile");
            i++;
            ai.addAndGet(1);
        };

        Thread t1 = tf.newThread(r);
        Thread t2 = tf.newThread(r);

        t1.start();
        t2.start();

        System.out.println("i value: " + i + ", expecting 2. This value is usually incorrect");
        System.out.println("ai value: " + ai + ", expecting 2");
    }

    public static void volatileTest_2() {

        Thread t1 = tf.newThread(ConcurrencySeries::synchro_1);

        Thread t2 = tf.newThread(ConcurrencySeries::synchro_2);

        t1.start();
        t2.start();
    }

    private static synchronized void synchro_1() {
        try {
            Thread.sleep(1000L);
            j++;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static synchronized void synchro_2() {
        System.out.println("j value: " + j);
    }

    public static void reentrantLocksTest() {
        Runnable r = ReentrantLockTest::doSomeTask;

        for (int i = 0; i < 5; i++) tf.newThread(r).start();
    }

    public static void play() {

        System.out.println("Concurrency Series: ");
        executorServiceTest();
        executorTest();
        runnableTest();
        futureTest();
        cyclicBarrierTest();
        volatileTest_1();
        volatileTest_2();
        reentrantLocksTest();
    }
}
