package org.Root;

public class Dispatcher {

    public void dispatch(Process p, CPU cpu) {
        System.out.println("[Dispatcher] Process " + p.getPid()
                + " READY → RUNNING");
        cpu.assignProcess(p);
    }
}
