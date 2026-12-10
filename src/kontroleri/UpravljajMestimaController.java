/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import domen.Mesto;
import forme.UIHelper;
import forme.UpravljajMestimaForma;
import forme.model.MestoTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import komunikacija.Komunikacija;

/**
 *
 * @author vldmrk
 */
public class UpravljajMestimaController {

    private UpravljajMestimaForma forma;

    public UpravljajMestimaController(UpravljajMestimaForma forma) {
        this.forma = forma;
    }

    public void setupButtons() {
        forma.getBtnDodaj().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addMesto();
            }
        });
    }

    public void loadMesta() {
        forma.getBtnDodaj().setEnabled(false);
        new SwingWorker<List<Mesto>, Void>() {
            @Override
            protected List<Mesto> doInBackground() {
                return Komunikacija.getInstanca().ucitajMesta();
            }

            @Override
            protected void done() {
                try {
                    forma.getTblMesta().setModel(new MestoTableModel(get()));
                } catch (Exception ex) {
                    UIHelper.showOperationError(forma, "Sistem ne može da učita mesta", ex);
                } finally {
                    forma.getBtnDodaj().setEnabled(true);
                }
            }
        }.execute();
    }

    private void addMesto() {
        String naziv = JOptionPane.showInputDialog(forma, "Unesite naziv mesta:");
        if (naziv == null || naziv.trim().isEmpty()) {
            UIHelper.showOperationError(forma, "Sistem ne može da kreira mesto", "Naziv ne sme biti prazan");
            return;
        }

        String adresa = JOptionPane.showInputDialog(forma, "Unesite adresu mesta (opciono):");
        if (adresa != null && adresa.trim().isEmpty()) {
            adresa = null;
        }

        Mesto mesto = new Mesto();
        mesto.setNaziv(naziv.trim());
        mesto.setAdresa(adresa == null ? null : adresa.trim());

        try {
            Komunikacija.getInstanca().kreirajMesto(mesto);
            loadMesta();
            UIHelper.showInfo(forma, "Sistem je kreirao mesto", "Uspeh");
        } catch (Exception ex) {
            UIHelper.showOperationError(forma, "Sistem ne može da kreira mesto", ex);
        }
    }
}
