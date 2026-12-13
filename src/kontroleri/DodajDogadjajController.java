package kontroleri;

import domen.Ansambl;
import domen.Dogadjaj;
import domen.Mesto;
import forme.DodajDogadjajForma;
import forme.FormaMod;
import forme.UIHelper;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.SwingWorker;
import komunikacija.Komunikacija;

public class DodajDogadjajController {

    private final DodajDogadjajForma forma;
    private final Runnable osveziListu;
    private Dogadjaj original;

    private static class PodaciZaFormu {
        private final List<Mesto> mesta;
        private final List<Ansambl> ansambli;

        private PodaciZaFormu(List<Mesto> mesta, List<Ansambl> ansambli) {
            this.mesta = mesta;
            this.ansambli = ansambli;
        }
    }

    public DodajDogadjajController(DodajDogadjajForma forma, Runnable osveziListu) {
        this.forma = forma;
        this.osveziListu = osveziListu;
        forma.addDodajActionListener(e -> sacuvaj(false));
        forma.addAzurirajActionListener(e -> sacuvaj(true));
    }

    public void otvoriFormu(FormaMod mod, Dogadjaj dogadjaj) {
        if (mod == FormaMod.IZMENI && dogadjaj == null) {
            UIHelper.showOperationError(forma, "Sistem ne može da učita događaj", "Događaj nije prosleđen");
            return;
        }

        original = dogadjaj;
        forma.setTitle(mod == FormaMod.DODAJ ? "Dodaj događaj" : "Izmeni događaj");
        forma.getjButtonDodaj().setVisible(mod == FormaMod.DODAJ);
        forma.getjButtonAzuriraj().setVisible(mod == FormaMod.IZMENI);
        postaviKontroleOmogucene(false);

        new SwingWorker<PodaciZaFormu, Void>() {
            @Override
            protected PodaciZaFormu doInBackground() {
                List<Mesto> mesta = Komunikacija.getInstanca().ucitajMesta();
                List<Ansambl> ansambli = Komunikacija.getInstanca().ucitajAnsamble();
                return new PodaciZaFormu(mesta, ansambli);
            }

            @Override
            protected void done() {
                try {
                    PodaciZaFormu podaci = get();
                    if (podaci.mesta == null || podaci.mesta.isEmpty()) {
                        UIHelper.showOperationError(forma, "Sistem ne može da otvori događaj", "Nema dostupnih mesta");
                        forma.dispose();
                        return;
                    }
                    if (podaci.ansambli == null || podaci.ansambli.isEmpty()) {
                        UIHelper.showOperationError(forma, "Sistem ne može da otvori događaj", "Nema dostupnih ansambala");
                        forma.dispose();
                        return;
                    }

                    for (Mesto mesto : podaci.mesta) {
                        forma.getjComboBoxMesto().addItem(mesto);
                    }
                    for (Ansambl ansambl : podaci.ansambli) {
                        forma.getjComboBoxAnsambl().addItem(ansambl);
                    }
                    if (mod == FormaMod.IZMENI) {
                        popuniFormu(dogadjaj);
                        UIHelper.showInfo(forma, "Sistem je učitao događaj", "Uspeh");
                    }
                    forma.pack();
                } catch (Exception ex) {
                    UIHelper.showOperationError(forma, "Sistem ne može da otvori događaj", ex);
                    forma.dispose();
                } finally {
                    postaviKontroleOmogucene(true);
                }
            }
        }.execute();

        forma.setLocationRelativeTo(forma.getOwner());
        forma.setVisible(true);
    }

    private void popuniFormu(Dogadjaj dogadjaj) {
        forma.getjTextFieldNaziv().setText(dogadjaj.getNaziv() == null ? "" : dogadjaj.getNaziv());
        if (dogadjaj.getDatum() != null) {
            forma.getjSpinnerDatum().setValue(java.sql.Date.valueOf(dogadjaj.getDatum()));
        }
        izaberiPoId(forma.getjComboBoxMesto(), dogadjaj.getMesto() == null ? -1 : dogadjaj.getMesto().getMestoID());
        izaberiPoId(forma.getjComboBoxAnsambl(), dogadjaj.getAnsambl() == null ? -1 : dogadjaj.getAnsambl().getAnsamblID());
    }

    private <T> void izaberiPoId(JComboBox<T> combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            Object item = combo.getItemAt(i);
            if (item instanceof Mesto && ((Mesto) item).getMestoID() == id) {
                combo.setSelectedIndex(i);
                return;
            }
            if (item instanceof Ansambl && ((Ansambl) item).getAnsamblID() == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void sacuvaj(boolean izmena) {
        String naziv = forma.getjTextFieldNaziv().getText().trim();
        if (naziv.isEmpty()) {
            UIHelper.showOperationError(forma, porukaOperacije(izmena), "Naziv događaja je obavezan");
            return;
        }

        Mesto mesto = (Mesto) forma.getjComboBoxMesto().getSelectedItem();
        Ansambl ansambl = (Ansambl) forma.getjComboBoxAnsambl().getSelectedItem();
        if (mesto == null || ansambl == null) {
            UIHelper.showOperationError(forma, porukaOperacije(izmena), "Izaberite mesto i ansambl");
            return;
        }

        Date izabraniDatum = (Date) forma.getjSpinnerDatum().getValue();
        LocalDate datum = Instant.ofEpochMilli(izabraniDatum.getTime())
            .atZone(ZoneId.systemDefault()).toLocalDate();
        Dogadjaj dogadjaj = izmena ? original : new Dogadjaj();
        dogadjaj.setNaziv(naziv);
        dogadjaj.setDatum(datum);
        dogadjaj.setMesto(mesto);
        dogadjaj.setAnsambl(ansambl);

        postaviKontroleOmogucene(false);
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                if (izmena) {
                    Komunikacija.getInstanca().izmeniDogadjaj(dogadjaj);
                } else {
                    Komunikacija.getInstanca().kreirajDogadjaj(dogadjaj);
                }
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    UIHelper.showInfo(forma, izmena ? "Sistem je zapamtio događaj" : "Sistem je kreirao događaj", "Uspeh");
                    forma.dispose();
                    osveziListu.run();
                } catch (Exception ex) {
                    postaviKontroleOmogucene(true);
                    UIHelper.showOperationError(forma, porukaOperacije(izmena), ex);
                }
            }
        }.execute();
    }

    private void postaviKontroleOmogucene(boolean omogucene) {
        forma.getjTextFieldNaziv().setEnabled(omogucene);
        forma.getjSpinnerDatum().setEnabled(omogucene);
        forma.getjComboBoxMesto().setEnabled(omogucene);
        forma.getjComboBoxAnsambl().setEnabled(omogucene);
        forma.getjButtonDodaj().setEnabled(omogucene);
        forma.getjButtonAzuriraj().setEnabled(omogucene);
    }

    private String porukaOperacije(boolean izmena) {
        return izmena ? "Sistem ne može da zapamti događaj" : "Sistem ne može da kreira događaj";
    }
}