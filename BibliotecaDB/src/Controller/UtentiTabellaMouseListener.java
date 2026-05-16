package Controller;
// Listener per la tabella degli utenti nella sezione "Utenti Registrati" dell'AdminWindow
import View.AdminWindow;
import View.DialogPrestiti;
import View.TabellaUtentiPanel;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UtentiTabellaMouseListener extends MouseAdapter
{
    private TabellaUtentiPanel panel;

    public UtentiTabellaMouseListener(TabellaUtentiPanel panel) {
        this.panel = panel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Intercettiamo il doppio click con il tasto sinistro
        if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {

            int idUtente = panel.getIDUtenteSelezionato();
            String username = panel.getUsernameUtenteSelezionato();

            if (idUtente != -1) {
                // Troviamo il Frame principale (AdminWindow) partendo dal pannello
                AdminWindow parentFrame = (AdminWindow) SwingUtilities.getWindowAncestor(panel);// Ora abbiamo l'ID dell'utente selezionato e il riferimento al frame principale

                // Apriamo la finestra di dialogo dei dettagli
                DialogPrestiti dialog = new DialogPrestiti(parentFrame, idUtente, username);
                dialog.setVisible(true);
            }
        }
    }
}
