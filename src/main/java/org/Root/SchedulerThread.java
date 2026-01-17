package org.Root;

public class SchedulerThread implements Runnable {

    private Scheduler scheduler;
    private Dispatcher dispatcher;
    private CPU cpu;

    private int tick = 0; // simulated time tick

    public SchedulerThread(Scheduler s, Dispatcher d, CPU c) {
        this.scheduler = s;
        this.dispatcher = d;
        this.cpu = c;
    }

    @Override
    public void run() {
        while (true) {
            tick++;


            scheduler.applyAging(tick);

            Process p = scheduler.getNextProcess();
            if (p == null) {
                sleep();
                continue;
            }

            dispatcher.dispatch(p, cpu);

            Process result = cpu.execute(scheduler.getTimeQuantum());

            if (result != null &&
                    result.getState() == ProcessState.READY) {

                scheduler.addProcess(result);
            }

            sleep();
        }
    }

    private void sleep() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException ignored) {}
    }
}
