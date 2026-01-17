package org.Root;

import java.util.ArrayList;
import java.util.List;

public class ThresholdAgingPolicy implements AgingPolicy {

    private final int threshold;
    private final int boost;

    public ThresholdAgingPolicy(int threshold, int boost) {
        this.threshold = threshold;
        this.boost = boost;
    }

    @Override
    public void apply(ReadyQueue readyQueue, int currentTick) {
        List<Process> temp = new ArrayList<>();

        while (!readyQueue.isPriorityEmpty()) {
            Process p = readyQueue.getNextPriority();

            p.incrementWaitTicks();

            if (p.getWaitTicks() >= threshold) {
                p.boostPriority(boost);
                p.resetWaitTicks();
            }

            temp.add(p);
        }

        for (Process p : temp) {
            readyQueue.addPriority(p);
        }
    }
}
