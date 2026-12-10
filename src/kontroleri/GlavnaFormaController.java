package kontroleri;

import domen.Administrator;
import domen.Ucesce;
import forme.GlavnaForma;
import forme.model.ModelTabeleUcesce;
import java.util.List;
import javax.swing.SwingWorker;

public class GlavnaFormaController {

    private final GlavnaForma gf;
    private boolean ucitavanjeUcesca;

    public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;
    }

    public void otvoriFormu() {
        Administrator ulogovani = coordinator.Coordinator.getInstanca().getAdmin();
        gf.getjLabelUlogovani().setText(ulogovani.getAdminIme());
        gf.getjLabelAdminID().setText(String.valueOf(ulogovani.getAdminID()));
        gf.setVisible(true);
        pripremiUcesceTabela();
    }

    private void pripremiUcesceTabela() {
        if (ucitavanjeUcesca) {
            return;
        }
        ucitavanjeUcesca = true;
        new SwingWorker<List<Ucesce>, Void>() {
            @Override
            protected List<Ucesce> doInBackground() {
                return komunikacija.Komunikacija.getInstanca().ucitajUcesca();
            }

            @Override
            protected void done() {
                try {
                    gf.getjTableUcesce().setModel(new ModelTabeleUcesce(get()));
                } catch (Exception ex) {
                    forme.UIHelper.showOperationError(gf, "Sistem ne može da učita učešća", ex);
                } finally {
                    ucitavanjeUcesca = false;
                }
            }
        }.execute();
    }

    public void osveziUcesceTabela() {
        pripremiUcesceTabela();
    }
}
