package org.onlywar.javastuff;

import java.util.concurrent.Executor;

public class Invoker implements Executor {
    @Override
    public void execute(Runnable command) {
        System.out.println("--I'm using the Invoker class implementing Executor");
        command.run();
    }
}
