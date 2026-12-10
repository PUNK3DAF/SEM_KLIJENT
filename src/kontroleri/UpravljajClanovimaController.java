package kontroleri;

import coordinator.Coordinator;
import domen.ClanDrustva;
import domen.Ucesce;
import domen.Uloga;
import forme.UIHelper;
import forme.UpravljajClanovimaForma;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingWorker;

public class UpravljajClanovimaController {

    private final UpravljajClanovimaForma dlg;
    private List<ClanDrustva> preOdabrani;
    private List<Uloga> uloge;

    private static class PocetniPodaci {
        private final List<ClanDrustva> clanovi;
        private final List<Uloga> uloge;

        private PocetniPodaci(List<ClanDrustva> clanovi, List<Uloga> uloge) {
            this.clanovi = clanovi;
            this.uloge = uloge;
        }
    }

    public UpravljajClanovimaController(UpravljajClanovimaForma dlg) {
        this.dlg = dlg;
        init();
    }

    private void init() {
        dlg.getjButtonDodaj().addActionListener(e -> moveSelected(dlg.getjListDostupni(), dlg.getjListOdabrani()));
        dlg.getjButtonObrisi().addActionListener(e -> moveSelected(dlg.getjListOdabrani(), dlg.getjListDostupni()));
        dlg.getjButtonSacuvaj().addActionListener(e -> handleSacuvaj());
        dlg.getjButtonIzadji().addActionListener(e -> dlg.dispose());
    }

    private void moveSelected(javax.swing.JList<ClanDrustva> from, javax.swing.JList<ClanDrustva> to) {
        javax.swing.DefaultListModel<ClanDrustva> fm = (javax.swing.DefaultListModel<ClanDrustva>) from.getModel();
        javax.swing.DefaultListModel<ClanDrustva> tm = (javax.swing.DefaultListModel<ClanDrustva>) to.getModel();
        List<ClanDrustva> toMove = new ArrayList<>();
        for (Object o : from.getSelectedValuesList()) {
            if (o instanceof ClanDrustva) {
                toMove.add((ClanDrustva) o);
            }
        }
        for (ClanDrustva c : toMove) {
            for (int i = 0; i < fm.size(); i++) {
                if (fm.get(i).getClanID() == c.getClanID()) {
                    fm.remove(i);
                    break;
                }
            }
            tm.addElement(c);
        }
        from.clearSelection();
        to.clearSelection();
    }

    private void handleSacuvaj() {
        List<ClanDrustva> sel = dlg.odabraniLista();
        java.util.Map<Integer, Integer> ulogeMap = new java.util.HashMap<>();
        for (ClanDrustva c : sel) {
            if (uloge == null || uloge.isEmpty()) {
                // nema šifarnika, fallback na ID 1
                ulogeMap.put(c.getClanID(), 1);
                continue;
            }

            Uloga defaultU = uloge.get(0);
            Object prevObj = coordinator.Coordinator.getInstanca().vratiParam("ulogeClanova");
            if (prevObj instanceof java.util.Map) {
                java.util.Map<?, ?> map = (java.util.Map<?, ?>) prevObj;
                Object prev = map.get(c.getClanID());
                if (prev instanceof Integer) {
                    int prevId = (Integer) prev;
                    for (Uloga u : uloge) {
                        if (u.getUlogaID() == prevId) {
                            defaultU = u;
                            break;
                        }
                    }
                }
            }

            javax.swing.JComboBox<Uloga> combo = new javax.swing.JComboBox<>(uloge.toArray(new Uloga[0]));
            combo.setSelectedItem(defaultU);
            int res = javax.swing.JOptionPane.showConfirmDialog(
                    dlg,
                    combo,
                    "Odaberite ulogu za člana " + c.getClanIme(),
                    javax.swing.JOptionPane.OK_CANCEL_OPTION,
                    javax.swing.JOptionPane.PLAIN_MESSAGE
            );
            Uloga chosenU = defaultU;
            if (res == javax.swing.JOptionPane.OK_OPTION && combo.getSelectedItem() instanceof Uloga) {
                chosenU = (Uloga) combo.getSelectedItem();
            }
            if (chosenU == null) {
                chosenU = defaultU;
            }
            ulogeMap.put(c.getClanID(), chosenU.getUlogaID());
        }

        Coordinator.getInstanca().dodajParam("izabraniClanovi", sel);
        Coordinator.getInstanca().dodajParam("ulogeClanova", ulogeMap);
        dlg.dispose();
    }

    public void open() {
        dlg.setLocationRelativeTo(null);
        postaviAkcijeOmogucene(false);
        new SwingWorker<PocetniPodaci, Void>() {
            @Override
            protected PocetniPodaci doInBackground() {
                List<ClanDrustva> all = komunikacija.Komunikacija.getInstanca().ucitajClanove();
                List<Uloga> dostupneUloge = komunikacija.Komunikacija.getInstanca().ucitajUloge();
                return new PocetniPodaci(all, dostupneUloge);
            }

            @Override
            protected void done() {
                try {
                    PocetniPodaci podaci = get();
                    uloge = podaci.uloge == null ? new ArrayList<>() : podaci.uloge;
                    postaviListe(podaci.clanovi == null ? new ArrayList<>() : podaci.clanovi);
                } catch (Exception ex) {
                    UIHelper.showOperationError(dlg, "Sistem ne može da učita članove i uloge", ex);
                } finally {
                    postaviAkcijeOmogucene(true);
                }
            }
        }.execute();
        dlg.setVisible(true);
    }

    private void postaviListe(List<ClanDrustva> sviClanovi) {
        preOdabrani = new ArrayList<>();
        Object selObj = Coordinator.getInstanca().vratiParam("izabraniClanovi");
        if (selObj instanceof List) {
            for (Object obj : (List<?>) selObj) {
                if (obj instanceof ClanDrustva) {
                    preOdabrani.add((ClanDrustva) obj);
                }
            }
        } else {
            Object ansamblObj = Coordinator.getInstanca().vratiParam("Ansambl");
            if (ansamblObj instanceof domen.Ansambl) {
                domen.Ansambl ansambl = (domen.Ansambl) ansamblObj;
                if (ansambl.getUcesca() != null) {
                    for (Ucesce ucesce : ansambl.getUcesca()) {
                        if (ucesce.getClan() != null) {
                            preOdabrani.add(ucesce.getClan());
                        }
                    }
                }
            }
        }

        List<ClanDrustva> dostupni = new ArrayList<>();
        for (ClanDrustva clan : sviClanovi) {
            boolean izabran = false;
            for (ClanDrustva postojeci : preOdabrani) {
                if (postojeci.getClanID() == clan.getClanID()) {
                    izabran = true;
                    break;
                }
            }
            if (!izabran) {
                dostupni.add(clan);
            }
        }
        dlg.setDostupni(dostupni);
        dlg.setOdabrani(preOdabrani);
    }

    private void postaviAkcijeOmogucene(boolean omogucene) {
        dlg.getjButtonDodaj().setEnabled(omogucene);
        dlg.getjButtonObrisi().setEnabled(omogucene);
        dlg.getjButtonSacuvaj().setEnabled(omogucene);
    }
}
