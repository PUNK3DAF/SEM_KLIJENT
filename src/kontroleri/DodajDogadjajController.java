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
import komunikacija.Komunikacija;

public class DodajDogadjajController {

    private final DodajDogadjajForma forma;
    private final Runnable osveziListu;
    private Dogadjaj original;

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

        try {
            List<Mesto> mesta = Komunikacija.getInstanca().ucitajMesta();
            List<Ansambl> ansambli = Komunikacija.getInstanca().ucitajAnsamble();
            if (mesta == null || mesta.isEmpty()) {
                UIHelper.showOperationError(forma, "Sistem ne može da otvori događaj", "Nema dostupnih mesta");
                return;
            }
            if (ansambli == null || ansambli.isEmpty()) {
                UIHelper.showOperationError(forma, "Sistem ne može da otvori događaj", "Nema dostupnih ansambala");
                return;
            }

            for (Mesto mesto : mesta) {
                forma.getjComboBoxMesto().addItem(mesto);
            }
            for (Ansambl ansambl : ansambli) {
                forma.getjComboBoxAnsambl().addItem(ansambl);
            }

            if (mod == FormaMod.DODAJ) {
                forma.setTitle("Dodaj događaj");
                forma.getjButtonDodaj().setVisible(true);
                forma.getjButtonAzuriraj().setVisible(false);
            } else {
                original = dogadjaj;
                forma.setTitle("Izmeni događaj");
                forma.getjButtonDodaj().setVisible(false);
                forma.getjButtonAzuriraj().setVisible(true);
                popuniFormu(dogadjaj);
            }

            forma.pack();
            forma.setLocationRelativeTo(null);
            forma.setVisible(true);
        } catch (Exception ex) {
            UIHelper.showOperationError(forma, "Sistem ne može da otvori događaj", ex);
        }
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

        try {
            if (izmena) {
                Komunikacija.getInstanca().izmeniDogadjaj(dogadjaj);
            } else {
                Komunikacija.getInstanca().kreirajDogadjaj(dogadjaj);
            }
            UIHelper.showInfo(forma, izmena ? "Sistem je zapamtio događaj" : "Sistem je kreirao događaj", "Uspeh");
            forma.dispose();
            osveziListu.run();
        } catch (Exception ex) {
            UIHelper.showOperationError(forma, porukaOperacije(izmena), ex);
        }
    }

    private String porukaOperacije(boolean izmena) {
        return izmena ? "Sistem ne može da zapamti događaj" : "Sistem ne može da kreira događaj";
    }
}