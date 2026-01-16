package org.Root;

import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {

        Scheduler scheduler = new Scheduler(2);
        CPU cpu = new CPU();
        Dispatcher dispatcher = new Dispatcher();

        scheduler.addProcess(new Process(1, 2, 5));
        scheduler.addProcess(new Process(2, 1, 3));
        scheduler.addProcess(new Process(3, 3, 4));
        scheduler.addProcess(new Process(1, 3, 7));
        scheduler.addProcess(new Process(2, 1, 4));
        scheduler.addProcess(new Process(3, 2, 6));
        scheduler.addProcess(new Process(4, 5, 3));
        scheduler.addProcess(new Process(5, 4, 5));
        scheduler.addProcess(new Process(6, 2, 8));

        Thread t1 = new Thread(
                new SchedulerThread(scheduler, dispatcher, cpu),
                "SchedulerThread"
        );

        Thread t2 = new Thread(
                new StateManagerThread(scheduler, new ArrayList<>()),
                "StateManagerThread"
        );

        t1.start();
        t2.start();
    }
}
