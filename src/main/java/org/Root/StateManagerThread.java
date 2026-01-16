package org.Root;

import java.util.Iterator;
import java.util.List;
public class StateManagerThread implements Runnable {

    private Scheduler scheduler;
    private List<Process> waitingList;

    public StateManagerThread(Scheduler s, List<Process> w) {
        scheduler = s;
        waitingList = w;
    }

    @Override
    public void run() {
        while (true) {
            for (Process p : waitingList) {
                if (p.ioCompleted()) {
                    p.setState(ProcessState.READY);
                    scheduler.addProcess(p);
                    System.out.println(
                            "[StateManagerThread] Process "
                                    + p.getPid() + " WAITING → READY");
                }
            }

            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
    }
}
