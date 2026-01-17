package org.Root;

public class CPU {
    private Process current;

    public synchronized void assignProcess(Process p) {
        current = p;
        p.setState(ProcessState.RUNNING);
    }

    public synchronized Process execute(int quantum) {
        if (current == null) return null;

        if (quantum <= 0) {
            // Priority scheduling: run to completion
            current.executeToCompletion();
        } else {
            current.execute(quantum);
        }

        Process finished = current;

        if (current.isFinished()) {
            System.out.println(
                    "[" + Thread.currentThread().getName() + "] Process "
                            + current.getPid() + " RUNNING → TERMINATED"
            );
            current.setState(ProcessState.TERMINATED);
        } else {
            System.out.println(
                    "[" + Thread.currentThread().getName() + "] Process "
                            + current.getPid() + " RUNNING → READY"
            );
            current.setState(ProcessState.READY);
        }

        current = null;
        return finished;
    }


    public synchronized boolean isIdle() {
        return current == null;
    }
}
