package Controller;

import View.FirstWindow; // Sostituisci con il nome esatto della tua finestra di login
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LogoutListener implements ActionListener {

    private JFrame finestraCorrente;

    public LogoutListener(JFrame finestraCorrente) {
        this.finestraCorrente = ((JFrame) finestraCorrente);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. Chiediamo conferma all'utente per sicurezza
        int scelta = JOptionPane.showConfirmDialog(finestraCorrente,
                "Sei sicuro di voler effettuare il logout?",
                "Conferma Logout",
                JOptionPane.YES_NO_OPTION);

        if (scelta == JOptionPane.YES_OPTION) {
            // 2. Chiudiamo e distruggiamo la finestra attuale (Admin o Cliente)
            finestraCorrente.dispose();

            // 3. Riapriamo la finestra iniziale
            // Nota: Se la tua classe iniziale richiede parametri nel costruttore, passali qui
            SwingUtilities.invokeLater(() -> {
                FirstWindow primaFinestra = new FirstWindow();
                primaFinestra.setVisible(true);
            });
        }
    }
}