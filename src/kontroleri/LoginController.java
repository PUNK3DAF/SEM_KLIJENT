package kontroleri;

import domen.Administrator;
import forme.LoginForma;
import forme.UIHelper;
import javax.swing.SwingWorker;

public class LoginController {

    private final LoginForma lf;

    public LoginController(LoginForma lf) {
        this.lf = lf;
        addActionListeners();
    }

    private void addActionListeners() {
        lf.loginAddActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String user = lf.getjTextFieldUsername().getText().trim();
        String pass = String.valueOf(lf.getjPasswordField1().getPassword());

        lf.getjButtonLogin().setEnabled(false);
        new SwingWorker<Administrator, Void>() {
            @Override
            protected Administrator doInBackground() {
                komunikacija.Komunikacija.getInstanca().konekcija();
                return komunikacija.Komunikacija.getInstanca().login(user, pass);
            }

            @Override
            protected void done() {
                try {
                    Administrator administrator = get();
                    if (administrator == null) {
                        UIHelper.showOperationError(lf, "Sistem ne može da pronađe administratora", "Pogrešni kredencijali za prijavu");
                        return;
                    }
                    coordinator.Coordinator.getInstanca().setAdmin(administrator);
                    UIHelper.showInfo(lf, "Uspešno ste se prijavili", "USPEH");
                    coordinator.Coordinator.getInstanca().otvoriGlavnuFormu();
                    lf.dispose();
                } catch (Exception ex) {
                    UIHelper.showOperationError(lf, "Sistem ne može da se poveže sa serverom", ex);
                } finally {
                    lf.getjButtonLogin().setEnabled(true);
                }
            }
        }.execute();
    }

    public void otvoriFormu() {
        lf.setVisible(true);
    }
}
