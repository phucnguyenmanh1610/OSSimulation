package org.Root;
public class SchedulerThread implements Runnable {

    private Scheduler scheduler;
    private Dispatcher dispatcher;
    private CPU cpu;

    public SchedulerThread(Scheduler s, Dispatcher d, CPU c) {
        this.scheduler = s;
        this.dispatcher = d;
        this.cpu = c;
    }

    @Override
    public void run() {
        while (true) {
            Process p = scheduler.getNextProcess();
            if (p == null) continue;

            dispatcher.dispatch(p, cpu);
            Process result = cpu.execute(scheduler.getTimeQuantum());

            if (result != null &&
                    result.getState() == ProcessState.READY) {
                scheduler.addProcess(result);
            }

            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }
    }
}
