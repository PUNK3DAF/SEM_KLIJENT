package kontroleri;

import domen.Zanr;
import forme.UIHelper;
import forme.UpravljajZanrovimaForma;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

public class UpravljajZanrovimaController {

    private final UpravljajZanrovimaForma forma;

    public UpravljajZanrovimaController(UpravljajZanrovimaForma forma) {
        this.forma = forma;
        init();
    }

    private void init() {
        forma.getjButtonDodaj().addActionListener(e -> handleDodaj());
        forma.getjButtonZatvori().addActionListener(e -> forma.dispose());
    }

    private void ucitajZanrove() {
        forma.getjButtonDodaj().setEnabled(false);
        new SwingWorker<List<Zanr>, Void>() {
            @Override
            protected List<Zanr> doInBackground() {
                return komunikacija.Komunikacija.getInstanca().ucitajZanrove();
            }

            @Override
            protected void done() {
                try {
                    forma.setZanrovi(get());
                } catch (Exception ex) {
                    UIHelper.showOperationError(forma, "Sistem ne može da učita žanrove", ex);
                } finally {
                    forma.getjButtonDodaj().setEnabled(true);
                }
            }
        }.execute();
    }

    private void handleDodaj() {
        String naziv = JOptionPane.showInputDialog(forma, "Unesite naziv žanra:", "Dodaj žanr", JOptionPane.PLAIN_MESSAGE);
        if (naziv == null || naziv.trim().isEmpty()) {
            UIHelper.showOperationError(forma, "Sistem ne može da kreira žanr", "Naziv ne sme biti prazan");
            return;
        }
        
        Zanr z = new Zanr();
        z.setNaziv(naziv.trim());
        
        try {
            komunikacija.Komunikacija.getInstanca().kreirajZanr(z);
            UIHelper.showInfo(forma, "Sistem je kreirao žanr", "Uspeh");
            ucitajZanrove();
        } catch (Exception ex) {
            UIHelper.showOperationError(forma, "Sistem ne može da kreira žanr", ex);
        }
    }

    public void open() {
        forma.setLocationRelativeTo(null);
        ucitajZanrove();
        forma.setVisible(true);
    }
}
