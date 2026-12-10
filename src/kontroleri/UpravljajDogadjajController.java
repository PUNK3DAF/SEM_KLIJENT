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
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import komunikacija.Komunikacija;

/**
 *
 * @author vldmrk
 */
public class UpravljajDogadjajController {

    private PrikazDogadjajForma forma;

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
        try {
            List<Dogadjaj> dogadjaji = Komunikacija.getInstanca().ucitajDogadjaje();
            DogadjajTableModel model = new DogadjajTableModel(dogadjaji);
            forma.getTblDogadjaji().setModel(model);
            adjustDogadjajiTableColumns(forma.getTblDogadjaji());
        } catch (Exception e) {
            UIHelper.showOperationError(forma, "Sistem ne može da učita događaje", e);
        }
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
        try {
            Dogadjaj dogadjaj = Komunikacija.getInstanca().ucitajDogadjaj(izabraniDogadjaj.getDogadjajID());
            if (dogadjaj == null) {
                UIHelper.showOperationError(forma, "Sistem ne može da učita događaj", "Događaj više ne postoji");
                return;
            }
            otvoriFormuDogadjaja(FormaMod.IZMENI, dogadjaj);
        } catch (Exception ex) {
            UIHelper.showOperationError(forma, "Sistem ne može da učita događaj", ex);
        }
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

            try {
                Komunikacija.getInstanca().obrisiDogadjaj(dogadjaj);
                loadDogadjaje();
                UIHelper.showInfo(forma, "Sistem je obrisao događaj", "Uspeh");
            } catch (Exception ex) {
                UIHelper.showOperationError(forma, "Sistem ne može da obriše događaj", ex);
            }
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
