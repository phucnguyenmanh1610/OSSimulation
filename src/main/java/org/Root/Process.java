package org.Root;

public class Process {

    private int pid;
    private int priority;
    private int remainingTime;
    private ProcessState state;

    public Process(int pid, int priority, int burstTime) {
        this.pid = pid;
        this.priority = priority;
        this.remainingTime = burstTime;
        this.state = ProcessState.NEW;
    }

    // ===== GETTERS =====
    public int getPid() {
        return pid;
    }

    public int getPriority() {
        return priority;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    public ProcessState getState() {
        return state;
    }

    // ===== SETTERS =====
    public void setState(ProcessState state) {
        this.state = state;
    }

    // ===== LOGIC =====
    public void execute(int quantum) {
        remainingTime -= quantum;
        if (remainingTime < 0) remainingTime = 0;
    }

    public boolean isFinished() {
        return remainingTime == 0;
    }

    // giả lập I/O
    public boolean ioCompleted() {
        return Math.random() < 0.3;
    }
}
