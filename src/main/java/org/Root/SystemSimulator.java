package org.Root;

public class SystemSimulator {

    private Scheduler scheduler;
    private Dispatcher dispatcher;
    private CPU cpu;

    public SystemSimulator(Scheduler scheduler) {
        this.scheduler = scheduler;
        this.dispatcher = new Dispatcher();
        this.cpu = new CPU();
    }

    public void run() {
        while (true) {
            Process next = scheduler.getNextProcess();
            if (next == null && cpu.isIdle()) break;

            if (next != null) {
                dispatcher.dispatch(next, cpu);
                Process result = cpu.execute(scheduler.getTimeQuantum());

                if (result != null &&
                        result.getState() == ProcessState.READY) {
                    scheduler.addProcess(result);
                }
            }
        }
        System.out.println("Simulation finished");
    }
}
