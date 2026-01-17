
package org.Root;

public interface AgingPolicy {
    void apply(ReadyQueue readyQueue, int currentTick);
}
