package org.Root;

import java.util.*;

public class ReadyQueue {

    // Round Robin queue
    private Queue<Process> rrQueue = new LinkedList<>();

    // Priority queue (priority nhỏ hơn = ưu tiên cao hơn)
    private PriorityQueue<Process> priorityQueue =
            new PriorityQueue<>(Comparator
                    .comparingInt(Process::getPriority));

    // ---------- Round Robin ----------
    public void addRR(Process p) {
        p.setState(ProcessState.READY);
        rrQueue.add(p);
    }

    public Process getNextRR() {
        return rrQueue.poll();
    }

    public boolean isRREmpty() {
        return rrQueue.isEmpty();
    }

    // ---------- Priority ----------
    public void addPriority(Process p) {
        p.setState(ProcessState.READY);
        priorityQueue.add(p);
    }

    public Process getNextPriority() {
        return priorityQueue.poll();
    }

    public boolean isPriorityEmpty() {
        return priorityQueue.isEmpty();
    }
}
