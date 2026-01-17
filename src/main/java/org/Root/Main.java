package org.Root;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Priority scheduling + aging
        Scheduler scheduler = new Scheduler(
                2,
                Scheduler.Policy.PRIORITY
        );

        // Custom aging: threshold = 3 ticks, boost = 2
        scheduler.setAgingPolicy(
                new ThresholdAgingPolicy(3, 2)
        );

        CPU cpu = new CPU();
        Dispatcher dispatcher = new Dispatcher();

        // 5 process
        scheduler.addProcess(new Process(1, 1, 4)); // high
        scheduler.addProcess(new Process(2, 4, 6)); // mid
        scheduler.addProcess(new Process(3, 8, 5)); // low -> aging
        scheduler.addProcess(new Process(4, 6, 7)); // low
        scheduler.addProcess(new Process(5, 2, 3)); // fairly high

        Thread schedulerThread = new Thread(
                new SchedulerThread(scheduler, dispatcher, cpu),
                "SchedulerThread"
        );

        Thread stateManagerThread = new Thread(
                new StateManagerThread(scheduler, new ArrayList<>()),
                "StateManagerThread"
        );

        schedulerThread.start();
        stateManagerThread.start();
    }
}
