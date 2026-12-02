package cat.pauferrer.rellotge;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalTime;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class FormulariProva extends JFrame {
    private static final long serialVersionUID = 1L;

    public FormulariProva() {
        super("Prova del rellotge digital");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        RellotgeDigital rellotge = new RellotgeDigital();
        JCheckBox format24Hores = new JCheckBox("Format de 24 hores", rellotge.isFormat24Hores());
        format24Hores.addActionListener(event -> rellotge.setFormat24Hores(format24Hores.isSelected()));

        LocalTime horaProposta = LocalTime.now().plusMinutes(1);
        JSpinner hora = new JSpinner(new SpinnerNumberModel(horaProposta.getHour(), 0, 23, 1));
        JSpinner minut = new JSpinner(new SpinnerNumberModel(horaProposta.getMinute(), 0, 59, 1));
        JTextField missatge = new JTextField(rellotge.getMissatgeAlarma(), 20);
        JLabel estat = new JLabel("Alarma desactivada");
        JButton activar = new JButton("Programa l’alarma");
        JButton desactivar = new JButton("Desactiva l’alarma");
        desactivar.setEnabled(false);

        activar.addActionListener(event -> {
            rellotge.setHoraAlarma((int) hora.getValue());
            rellotge.setMinutAlarma((int) minut.getValue());
            rellotge.setMissatgeAlarma(missatge.getText());
            rellotge.setAlarmaActiva(true);
            desactivar.setEnabled(true);
            estat.setText("Alarma programada a les %02d:%02d"
                    .formatted(rellotge.getHoraAlarma(), rellotge.getMinutAlarma()));
        });
        desactivar.addActionListener(event -> {
            rellotge.setAlarmaActiva(false);
            desactivar.setEnabled(false);
            estat.setText("Alarma desactivada");
        });
        rellotge.addAlarmaListener(event -> JOptionPane.showMessageDialog(
                this, event.getMissatge(), "Alarma", JOptionPane.INFORMATION_MESSAGE));

        JPanel camps = new JPanel(new GridLayout(0, 2, 8, 8));
        camps.add(format24Hores);
        camps.add(new JLabel());
        camps.add(new JLabel("Hora de l’alarma (0–23)"));
        camps.add(hora);
        camps.add(new JLabel("Minut (0–59)"));
        camps.add(minut);
        camps.add(new JLabel("Missatge"));
        camps.add(missatge);
        camps.add(activar);
        camps.add(desactivar);

        JPanel contingut = new JPanel(new BorderLayout(0, 12));
        contingut.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        contingut.add(rellotge, BorderLayout.NORTH);
        contingut.add(camps, BorderLayout.CENTER);
        contingut.add(estat, BorderLayout.SOUTH);
        setContentPane(contingut);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormulariProva().setVisible(true));
    }
}
