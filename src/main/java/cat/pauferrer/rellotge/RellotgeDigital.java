package cat.pauferrer.rellotge;

import java.awt.BorderLayout;
import java.awt.Font;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class RellotgeDigital extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMAT_24 = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter FORMAT_12 = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);

    private final JLabel etiquetaHora = new JLabel("", SwingConstants.CENTER);
    private transient Timer temporitzador;
    private transient LocalDateTime darrerAvis;

    private boolean format24Hores = true;
    private boolean alarmaActiva;
    private int horaAlarma;
    private int minutAlarma;
    private String missatgeAlarma = "Ha sonat l’alarma!";

    public RellotgeDigital() {
        super(new BorderLayout());
        etiquetaHora.setFont(new Font(Font.MONOSPACED, Font.BOLD, 32));
        add(etiquetaHora, BorderLayout.CENTER);
        mostrarHora(LocalDateTime.now());
    }

    public boolean isFormat24Hores() {
        return format24Hores;
    }

    public void setFormat24Hores(boolean format24Hores) {
        this.format24Hores = format24Hores;
        mostrarHora(LocalDateTime.now());
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma < 0 || horaAlarma > 23) {
            throw new IllegalArgumentException("L’hora de l’alarma ha d’estar entre 0 i 23.");
        }
        this.horaAlarma = horaAlarma;
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if (minutAlarma < 0 || minutAlarma > 59) {
            throw new IllegalArgumentException("El minut de l’alarma ha d’estar entre 0 i 59.");
        }
        this.minutAlarma = minutAlarma;
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma) {
        this.missatgeAlarma = missatgeAlarma;
    }

    public void addAlarmaListener(AlarmaListener listener) {
        listenerList.add(AlarmaListener.class, listener);
    }

    public void removeAlarmaListener(AlarmaListener listener) {
        listenerList.remove(AlarmaListener.class, listener);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        temporitzador = new Timer(1000, event -> actualitzar(LocalDateTime.now()));
        temporitzador.setInitialDelay(0);
        temporitzador.start();
    }

    @Override
    public void removeNotify() {
        if (temporitzador != null) {
            temporitzador.stop();
            temporitzador = null;
        }
        super.removeNotify();
    }

    void actualitzar(LocalDateTime ara) {
        mostrarHora(ara);
        LocalDateTime minutActual = ara.truncatedTo(ChronoUnit.MINUTES);
        if (alarmaActiva && ara.getHour() == horaAlarma && ara.getMinute() == minutAlarma
                && !minutActual.equals(darrerAvis)) {
            darrerAvis = minutActual;
            AlarmaEvent event = new AlarmaEvent(this, missatgeAlarma);
            for (AlarmaListener listener : listenerList.getListeners(AlarmaListener.class)) {
                listener.alarmaActivada(event);
            }
        }
    }

    private void mostrarHora(LocalDateTime hora) {
        DateTimeFormatter format = format24Hores ? FORMAT_24 : FORMAT_12;
        etiquetaHora.setText(hora.format(format));
    }
}
