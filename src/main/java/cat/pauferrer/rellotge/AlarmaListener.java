package cat.pauferrer.rellotge;

import java.util.EventListener;

@FunctionalInterface
public interface AlarmaListener extends EventListener {
    void alarmaActivada(AlarmaEvent event);
}
