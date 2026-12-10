/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import domen.Dogadjaj;
import forme.DodajDogadjajForma;
import forme.FormaMod;
import forme.PrikazDogadjajForma;
import forme.UIHelper;
import forme.model.DogadjajTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingWorker;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import komunikacija.Komunikacija;

/**
 *
 * @author vldmrk
 */
public class UpravljajDogadjajController {

    private PrikazDogadjajForma forma;
    private boolean ucitavanjeDogadjaja;

    public UpravljajDogadjajController(PrikazDogadjajForma forma) {
        this.forma = forma;
    }

    public void setupButtons() {
        forma.getBtnDodaj().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDogadjaj();
            }
        });

        forma.getBtnIzmeni().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editDogadjaj();
            }
        });

        forma.getBtnObrisi().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteDogadjaj();
            }
        });
    }

    public void loadDogadjaje() {
        if (ucitavanjeDogadjaja) {
            return;
        }
        ucitavanjeDogadjaja = true;
        postaviAkcijeOmogucene(false);

        new SwingWorker<List<Dogadjaj>, Void>() {
            @Override
            protected List<Dogadjaj> doInBackground() {
                return Komunikacija.getInstanca().ucitajDogadjaje();
            }

            @Override
            protected void done() {
                try {
                    List<Dogadjaj> dogadjaji = get();
                    DogadjajTableModel model = new DogadjajTableModel(dogadjaji);
                    forma.getTblDogadjaji().setModel(model);
                    adjustDogadjajiTableColumns(forma.getTblDogadjaji());
                } catch (Exception ex) {
                    UIHelper.showOperationError(forma, "Sistem ne može da učita događaje", ex);
                } finally {
                    ucitavanjeDogadjaja = false;
                    postaviAkcijeOmogucene(true);
                }
            }
        }.execute();
    }

    private void postaviAkcijeOmogucene(boolean omogucene) {
        forma.getBtnDodaj().setEnabled(omogucene);
        forma.getBtnIzmeni().setEnabled(omogucene);
        forma.getBtnObrisi().setEnabled(omogucene);
    }

    private void addDogadjaj() {
        otvoriFormuDogadjaja(FormaMod.DODAJ, null);
    }

    private void editDogadjaj() {
        int selectedRow = forma.getTblDogadjaji().getSelectedRow();
        if (selectedRow == -1) {
            UIHelper.showOperationError(forma, "Sistem ne može da učita događaj", "Nije selektovan događaj");
            return;
        }

        int modelRow = forma.getTblDogadjaji().convertRowIndexToModel(selectedRow);
        Dogadjaj izabraniDogadjaj = ((DogadjajTableModel) forma.getTblDogadjaji().getModel())
                .getDogadjajAt(modelRow);
        postaviAkcijeOmogucene(false);
        new SwingWorker<Dogadjaj, Void>() {
            @Override
            protected Dogadjaj doInBackground() throws Exception {
                return Komunikacija.getInstanca().ucitajDogadjaj(izabraniDogadjaj.getDogadjajID());
            }

            @Override
            protected void done() {
                try {
                    Dogadjaj dogadjaj = get();
                    if (dogadjaj == null) {
                        UIHelper.showOperationError(forma, "Sistem ne može da učita događaj", "Događaj više ne postoji");
                        return;
                    }
                    otvoriFormuDogadjaja(FormaMod.IZMENI, dogadjaj);
                } catch (Exception ex) {
                    UIHelper.showOperationError(forma, "Sistem ne može da učita događaj", ex);
                } finally {
                    postaviAkcijeOmogucene(true);
                }
            }
        }.execute();
    }

    private void otvoriFormuDogadjaja(FormaMod mod, Dogadjaj dogadjaj) {
        DodajDogadjajForma formaDogadjaja = new DodajDogadjajForma(forma, true);
        DodajDogadjajController controller = new DodajDogadjajController(formaDogadjaja, this::loadDogadjaje);
        controller.otvoriFormu(mod, dogadjaj);
    }

    private void deleteDogadjaj() {
        int selectedRow = forma.getTblDogadjaji().getSelectedRow();
        if (selectedRow == -1) {
            UIHelper.showOperationError(forma, "Sistem ne može da obriše događaj", "Nije selektovan događaj");
            return;
        }

        int modelRow = forma.getTblDogadjaji().convertRowIndexToModel(selectedRow);
        DogadjajTableModel model = (DogadjajTableModel) forma.getTblDogadjaji().getModel();
        Dogadjaj dogadjaj = model.getDogadjajAt(modelRow);

        int confirm = JOptionPane.showConfirmDialog(forma,
                "Da li ste sigurni da želite da obrišete ovaj događaj?",
                "Potvrda brisanja",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            postaviAkcijeOmogucene(false);
            new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() throws Exception {
                    Komunikacija.getInstanca().obrisiDogadjaj(dogadjaj);
                    return null;
                }

                @Override
                protected void done() {
                    try {
                        get();
                        UIHelper.showInfo(forma, "Sistem je obrisao događaj", "Uspeh");
                        loadDogadjaje();
                    } catch (Exception ex) {
                        postaviAkcijeOmogucene(true);
                        UIHelper.showOperationError(forma, "Sistem ne može da obriše događaj", ex);
                    }
                }
            }.execute();
        }
    }

    private void adjustDogadjajiTableColumns(JTable table) {
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        int rowCount = table.getRowCount();

        for (int col = 0; col < table.getColumnCount(); col++) {
            TableColumn column = table.getColumnModel().getColumn(col);
            int width = 50;

            TableCellRenderer headerRenderer = table.getTableHeader().getDefaultRenderer();
            java.awt.Component headerComp = headerRenderer.getTableCellRendererComponent(
                    table, column.getHeaderValue(), false, false, 0, col);
            width = Math.max(width, headerComp.getPreferredSize().width + 12);

            for (int row = 0; row < rowCount; row++) {
                TableCellRenderer cellRenderer = table.getCellRenderer(row, col);
                java.awt.Component cellComp = cellRenderer.getTableCellRendererComponent(
                        table, table.getValueAt(row, col), false, false, row, col);
                width = Math.max(width, cellComp.getPreferredSize().width + 12);
            }

            column.setPreferredWidth(Math.min(width, 400));
        }
    }
}
