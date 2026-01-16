package org.Root;

import java.util.LinkedList;
import java.util.Queue;

public class Scheduler {
    private Queue<Process> readyQueue = new LinkedList<>();
    private int timeQuantum;

    public Scheduler(int quantum) {
        this.timeQuantum = quantum;
    }

    public synchronized void addProcess(Process p) {
        p.setState(ProcessState.READY);
        readyQueue.add(p);
    }

    public synchronized Process getNextProcess() {
        return readyQueue.poll();
    }

    public int getTimeQuantum() {
        return timeQuantum;
    }
}


