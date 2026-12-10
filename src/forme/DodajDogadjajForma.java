package forme;

import domen.Ansambl;
import domen.Mesto;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;

public class DodajDogadjajForma extends JFrame {

    public DodajDogadjajForma() {
        initComponents();
        spnDatum.setModel(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
        spnDatum.setEditor(new JSpinner.DateEditor(spnDatum, "yyyy-MM-dd"));
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblNaziv = new javax.swing.JLabel();
        lblDatum = new javax.swing.JLabel();
        lblMesto = new javax.swing.JLabel();
        lblAnsambl = new javax.swing.JLabel();
        txtNaziv = new javax.swing.JTextField();
        spnDatum = new javax.swing.JSpinner();
        cmbMesto = new javax.swing.JComboBox();
        cmbAnsambl = new javax.swing.JComboBox();
        btnDodaj = new javax.swing.JButton();
        btnAzuriraj = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Događaj");

        lblNaziv.setText("Naziv:");
        lblDatum.setText("Datum:");
        lblMesto.setText("Mesto:");
        lblAnsambl.setText("Ansambl:");
        btnDodaj.setText("DODAJ");
        btnAzuriraj.setText("AŽURIRAJ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNaziv)
                            .addComponent(lblDatum)
                            .addComponent(lblMesto)
                            .addComponent(lblAnsambl))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtNaziv, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                            .addComponent(spnDatum)
                            .addComponent(cmbMesto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbAnsambl, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnDodaj)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAzuriraj)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNaziv)
                    .addComponent(txtNaziv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDatum)
                    .addComponent(spnDatum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMesto)
                    .addComponent(cmbMesto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAnsambl)
                    .addComponent(cmbAnsambl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDodaj)
                    .addComponent(btnAzuriraj))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void addDodajActionListener(ActionListener listener) {
        btnDodaj.addActionListener(listener);
    }

    public void addAzurirajActionListener(ActionListener listener) {
        btnAzuriraj.addActionListener(listener);
    }

    public JTextField getTxtNaziv() {
        return txtNaziv;
    }

    public JSpinner getSpnDatum() {
        return spnDatum;
    }

    public JComboBox getCmbMesto() {
        return cmbMesto;
    }

    public JComboBox getCmbAnsambl() {
        return cmbAnsambl;
    }

    public JButton getBtnDodaj() {
        return btnDodaj;
    }

    public JButton getBtnAzuriraj() {
        return btnAzuriraj;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAzuriraj;
    private javax.swing.JButton btnDodaj;
    private javax.swing.JComboBox cmbAnsambl;
    private javax.swing.JComboBox cmbMesto;
    private javax.swing.JLabel lblAnsambl;
    private javax.swing.JLabel lblDatum;
    private javax.swing.JLabel lblMesto;
    private javax.swing.JLabel lblNaziv;
    private javax.swing.JSpinner spnDatum;
    private javax.swing.JTextField txtNaziv;
    // End of variables declaration//GEN-END:variables
}