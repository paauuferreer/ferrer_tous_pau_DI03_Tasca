package cat.pauferrer.rellotge;

import java.util.EventObject;

public class AlarmaEvent extends EventObject {
    private static final long serialVersionUID = 1L;
    private final String missatge;

    public AlarmaEvent(RellotgeDigital rellotge, String missatge) {
        super(rellotge);
        this.missatge = missatge;
    }

    public String getMissatge() {
        return missatge;
    }
}
