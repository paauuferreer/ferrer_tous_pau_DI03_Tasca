package cat.pauferrer.rellotge;

import java.time.LocalTime;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class FormulariProva extends JFrame {
    private static final long serialVersionUID = 1L;

    public FormulariProva() {
        initComponents();

        LocalTime horaProposta = LocalTime.now().plusMinutes(1);
        hora.setModel(new SpinnerNumberModel(horaProposta.getHour(), 0, 23, 1));
        minut.setModel(new SpinnerNumberModel(horaProposta.getMinute(), 0, 59, 1));
        missatge.setText(rellotge.getMissatgeAlarma());
        rellotge.setFormat24Hores(format24Hores.isSelected());

        format24Hores.addActionListener(event -> rellotge.setFormat24Hores(format24Hores.isSelected()));
        activar.addActionListener(event -> programarAlarma());
        desactivar.addActionListener(event -> desactivarAlarma());
        rellotge.addAlarmaListener(event -> JOptionPane.showMessageDialog(
                this, event.getMissatge(), "Alarma", JOptionPane.INFORMATION_MESSAGE));
        setLocationRelativeTo(null);
    }

    private void programarAlarma() {
        rellotge.setHoraAlarma((int) hora.getValue());
        rellotge.setMinutAlarma((int) minut.getValue());
        rellotge.setMissatgeAlarma(missatge.getText());
        rellotge.setAlarmaActiva(true);
        desactivar.setEnabled(true);
        estat.setText("Alarma programada a les %02d:%02d"
                .formatted(rellotge.getHoraAlarma(), rellotge.getMinutAlarma()));
    }

    private void desactivarAlarma() {
        rellotge.setAlarmaActiva(false);
        desactivar.setEnabled(false);
        estat.setText("Alarma desactivada");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        rellotge = new RellotgeDigital();
        format24Hores = new JCheckBox();
        etiquetaHora = new JLabel();
        hora = new JSpinner();
        etiquetaMinut = new JLabel();
        minut = new JSpinner();
        etiquetaMissatge = new JLabel();
        missatge = new JTextField();
        activar = new JButton();
        desactivar = new JButton();
        estat = new JLabel();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Prova del rellotge digital");

        format24Hores.setSelected(true);
        format24Hores.setText("Format de 24 hores");
        etiquetaHora.setText("Hora de l'alarma (0-23)");
        etiquetaMinut.setText("Minut (0-59)");
        etiquetaMissatge.setText("Missatge");
        missatge.setColumns(20);
        activar.setText("Programa l'alarma");
        desactivar.setText("Desactiva l'alarma");
        desactivar.setEnabled(false);
        estat.setText("Alarma desactivada");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(rellotge, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(format24Hores)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(etiquetaHora)
                                        .addComponent(etiquetaMinut)
                                        .addComponent(etiquetaMissatge)
                                        .addComponent(activar))
                                .addGap(8)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(hora, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(minut, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(missatge, GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(desactivar)))
                        .addComponent(estat))
                .addContainerGap());
        layout.setVerticalGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rellotge, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(8)
                .addComponent(format24Hores)
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(etiquetaHora)
                        .addComponent(hora, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(etiquetaMinut)
                        .addComponent(minut, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(etiquetaMissatge)
                        .addComponent(missatge, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGap(8)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(activar)
                        .addComponent(desactivar))
                .addGap(8)
                .addComponent(estat)
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        pack();
    }
    // </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormulariProva().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton activar;
    private JButton desactivar;
    private JLabel estat;
    private JLabel etiquetaHora;
    private JLabel etiquetaMinut;
    private JLabel etiquetaMissatge;
    private JCheckBox format24Hores;
    private JSpinner hora;
    private JTextField missatge;
    private JSpinner minut;
    private RellotgeDigital rellotge;
    // End of variables declaration//GEN-END:variables
}
