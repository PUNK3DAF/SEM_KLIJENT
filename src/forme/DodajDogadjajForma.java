package forme;

import domen.Ansambl;
import domen.Mesto;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;

public class DodajDogadjajForma extends javax.swing.JDialog {

    public DodajDogadjajForma(java.awt.Dialog parent, boolean modal) {
        super(parent, modal);
        initComponents();
        inicijalizujDatum();
        setLocationRelativeTo(parent);
    }

    public DodajDogadjajForma(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        inicijalizujDatum();
        setLocationRelativeTo(parent);
    }

    private void inicijalizujDatum() {
        jSpinnerDatum.setModel(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        jSpinnerDatum.setEditor(new JSpinner.DateEditor(jSpinnerDatum, "yyyy-MM-dd"));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jLabelNaziv = new javax.swing.JLabel();
        jLabelDatum = new javax.swing.JLabel();
        jLabelMesto = new javax.swing.JLabel();
        jLabelAnsambl = new javax.swing.JLabel();
        jTextFieldNaziv = new javax.swing.JTextField();
        jSpinnerDatum = new javax.swing.JSpinner();
        jComboBoxMesto = new javax.swing.JComboBox<>();
        jComboBoxAnsambl = new javax.swing.JComboBox<>();
        jButtonDodaj = new javax.swing.JButton();
        jButtonAzuriraj = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Događaj");

        jLabelNaziv.setText("Naziv:");
        jLabelDatum.setText("Datum:");
        jLabelMesto.setText("Mesto:");
        jLabelAnsambl.setText("Ansambl:");
        jButtonDodaj.setText("DODAJ");
        jButtonAzuriraj.setText("AŽURIRAJ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelNaziv)
                            .addComponent(jLabelDatum)
                            .addComponent(jLabelMesto)
                            .addComponent(jLabelAnsambl))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldNaziv, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                            .addComponent(jSpinnerDatum)
                            .addComponent(jComboBoxMesto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBoxAnsambl, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButtonDodaj)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonAzuriraj)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNaziv)
                    .addComponent(jTextFieldNaziv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelDatum)
                    .addComponent(jSpinnerDatum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelMesto)
                    .addComponent(jComboBoxMesto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelAnsambl)
                    .addComponent(jComboBoxAnsambl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonDodaj)
                    .addComponent(jButtonAzuriraj))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void addDodajActionListener(ActionListener listener) {
        jButtonDodaj.addActionListener(listener);
    }

    public void addAzurirajActionListener(ActionListener listener) {
        jButtonAzuriraj.addActionListener(listener);
    }

    public JTextField getjTextFieldNaziv() {
        return jTextFieldNaziv;
    }

    public JSpinner getjSpinnerDatum() {
        return jSpinnerDatum;
    }

    public JComboBox<Mesto> getjComboBoxMesto() {
        return jComboBoxMesto;
    }

    public JComboBox<Ansambl> getjComboBoxAnsambl() {
        return jComboBoxAnsambl;
    }

    public JButton getjButtonDodaj() {
        return jButtonDodaj;
    }

    public JButton getjButtonAzuriraj() {
        return jButtonAzuriraj;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAzuriraj;
    private javax.swing.JButton jButtonDodaj;
    private javax.swing.JComboBox<domen.Ansambl> jComboBoxAnsambl;
    private javax.swing.JComboBox<domen.Mesto> jComboBoxMesto;
    private javax.swing.JLabel jLabelAnsambl;
    private javax.swing.JLabel jLabelDatum;
    private javax.swing.JLabel jLabelMesto;
    private javax.swing.JLabel jLabelNaziv;
    private javax.swing.JSpinner jSpinnerDatum;
    private javax.swing.JTextField jTextFieldNaziv;
    // End of variables declaration//GEN-END:variables
}