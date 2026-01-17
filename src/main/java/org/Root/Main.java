package org.Root;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== OS Kernel Scheduling Simulation (PRIORITY + MULTI-THREADING) ===");

        // 1️ Scheduler: Priority scheduling
        Scheduler scheduler = new Scheduler(
                2,
                Scheduler.Policy.PRIORITY
        );

        // Aging policy (avoid starvation)
        scheduler.setAgingPolicy(
                new ThresholdAgingPolicy(3, 2)
        );

        // Core kernel modules
        CPU cpu = new CPU();
        Dispatcher dispatcher = new Dispatcher();

        //  Create processes
        Process p1 = new Process(1, 1, 4); // highest priority
        Process p2 = new Process(2, 4, 6);
        Process p3 = new Process(3, 8, 5); // lowest -> aging
        Process p4 = new Process(4, 6, 7);
        Process p5 = new Process(5, 2, 3);

        scheduler.addProcess(p1);
        scheduler.addProcess(p2);
        scheduler.addProcess(p3);
        scheduler.addProcess(p4);
        scheduler.addProcess(p5);

        //  Waiting list for I/O simulation
        List<Process> waitingList = new ArrayList<>();

        // Kernel threads
        Thread schedulerThread = new Thread(
                new SchedulerThread(scheduler, dispatcher, cpu),
                "SchedulerThread"
        );

        Thread stateManagerThread = new Thread(
                new StateManagerThread(scheduler, waitingList),
                "StateManagerThread"
        );

        //  Start threads concurrently
        schedulerThread.start();
        stateManagerThread.start();

        //  Simulate I/O blocking (process enters WAITING)
        new Thread(() -> {
            try {
                Thread.sleep(2000);
                System.out.println(
                        "[Main] Process " + p3.getPid() + " RUNNING → WAITING (I/O)"
                );
                p3.setState(ProcessState.WAITING);
                waitingList.add(p3);
            } catch (InterruptedException ignored) {}
        }, "IO-Simulator").start();
    }
}
