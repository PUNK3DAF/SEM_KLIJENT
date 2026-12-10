package kontroleri;

import domen.Uloga;
import forme.UIHelper;
import forme.UpravljajUlogamaForma;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

public class UpravljajUlogamaController {

    private final UpravljajUlogamaForma forma;

    public UpravljajUlogamaController(UpravljajUlogamaForma forma) {
        this.forma = forma;
        init();
    }

    private void init() {
        forma.getjButtonDodaj().addActionListener(e -> handleDodaj());
        forma.getjButtonZatvori().addActionListener(e -> forma.dispose());
    }

    private void ucitajUloge() {
        forma.getjButtonDodaj().setEnabled(false);
        new SwingWorker<List<Uloga>, Void>() {
            @Override
            protected List<Uloga> doInBackground() {
                return komunikacija.Komunikacija.getInstanca().ucitajUloge();
            }

            @Override
            protected void done() {
                try {
                    forma.setUloge(get());
                } catch (Exception ex) {
                    UIHelper.showOperationError(forma, "Sistem ne može da učita uloge", ex);
                } finally {
                    forma.getjButtonDodaj().setEnabled(true);
                }
            }
        }.execute();
    }

    private void handleDodaj() {
        String naziv = JOptionPane.showInputDialog(forma, "Unesite naziv uloge:", "Dodaj ulogu", JOptionPane.PLAIN_MESSAGE);
        if (naziv == null || naziv.trim().isEmpty()) {
            UIHelper.showOperationError(forma, "Sistem ne može da kreira ulogu", "Naziv ne sme biti prazan");
            return;
        }

        Uloga u = new Uloga();
        u.setNaziv(naziv.trim());

        try {
            komunikacija.Komunikacija.getInstanca().kreirajUlogu(u);
            UIHelper.showInfo(forma, "Sistem je kreirao ulogu", "Uspeh");
            ucitajUloge();
        } catch (Exception ex) {
            UIHelper.showOperationError(forma, "Sistem ne može da kreira ulogu", ex);
        }
    }

    public void open() {
        forma.setLocationRelativeTo(null);
        ucitajUloge();
        forma.setVisible(true);
    }
}
