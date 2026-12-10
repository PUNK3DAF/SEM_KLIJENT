package forme;

import domen.Ansambl;
import domen.Mesto;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.BorderFactory;

public class DodajDogadjajForma extends JFrame {

    private final JTextField txtNaziv = new JTextField(24);
    private final JSpinner spnDatum = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
    private final JComboBox<Mesto> cmbMesto = new JComboBox<>();
    private final JComboBox<Ansambl> cmbAnsambl = new JComboBox<>();
    private final JButton btnDodaj = new JButton("DODAJ");
    private final JButton btnAzuriraj = new JButton("AŽURIRAJ");

    public DodajDogadjajForma() {
        setTitle("Događaj");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));
        ((JSpinner.DateEditor) spnDatum.getEditor()).getFormat().applyPattern("yyyy-MM-dd");

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBorder(BorderFactory.createEmptyBorder(18, 18, 4, 18));
        addField(fields, "Naziv:", txtNaziv, 0);
        addField(fields, "Datum:", spnDatum, 1);
        addField(fields, "Mesto:", cmbMesto, 2);
        addField(fields, "Ansambl:", cmbAnsambl, 3);

        JPanel buttons = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        buttons.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        buttons.add(btnDodaj);
        buttons.add(btnAzuriraj);

        add(fields, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
    }

    private void addField(JPanel panel, String label, JComponent component, int row) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.LINE_START;
        labelConstraints.insets = new Insets(6, 4, 6, 12);
        panel.add(new JLabel(label), labelConstraints);

        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = row;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(6, 4, 6, 4);
        panel.add(component, fieldConstraints);
    }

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

    public JComboBox<Mesto> getCmbMesto() {
        return cmbMesto;
    }

    public JComboBox<Ansambl> getCmbAnsambl() {
        return cmbAnsambl;
    }

    public JButton getBtnDodaj() {
        return btnDodaj;
    }

    public JButton getBtnAzuriraj() {
        return btnAzuriraj;
    }
}