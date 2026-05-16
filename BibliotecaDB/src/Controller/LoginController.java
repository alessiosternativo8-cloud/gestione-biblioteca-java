package Controller;

import javax.swing.JOptionPane;
import Business.UtenteBusiness;
import Model.LoginResponse;
import Model.Utente;
import View.AdminWindow;
import View.ClienteWindow;
import View.FirstWindow;
// Questo controller gestisce il flusso logico del login, interagendo con la FirstWindow e il Business Layer.
public class LoginController {

    private FirstWindow view; // Riferimento alla finestra di login per poter mostrare messaggi e navigare verso le altre finestre.

    public LoginController(FirstWindow view) {
        this.view = view;
    }

    /**
     * Gestisce il flusso logico del login una volta che i dati sono stati raccolti.
     */
    public void gestisciLogin(String username, String password) {

        // 1. Controllo di base (Evitiamo di interrogare il DB se i campi sono vuoti)
        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Per favore, compila tutti i campi!", "Campi Incompleti", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Chiamata al tuo metodo di Business ottimizzato
        LoginResponse response = UtenteBusiness.getInstance().login(username, password);

        // 3. Gestione del risultato tramite la tua Enum
        if (response.getResult() == LoginResponse.LoginResult.LOGIN_OK) {
            // Mostriamo il tuo messaggio personalizzato ("Benvenuto [Nome]!")

            JOptionPane.showMessageDialog(view, response.getMessage(), "Accesso Eseguito", JOptionPane.INFORMATION_MESSAGE);

            Utente utenteLoggato = response.getUtente();
            view.dispose(); // Chiudiamo la prima finestra di login.

            // 4. Bivio di navigazione basato sul ruolo dell'utente
            if (utenteLoggato.getRuolo().equalsIgnoreCase("A")) {
                 new AdminWindow(utenteLoggato); // Avvia la finestra Admin
            } else {
                 new ClienteWindow(utenteLoggato); // Avvia la finestra Cliente
            }

        } else {
            // Se il login fallisce, mostriamo il messaggio d'errore specifico impostato dal Business
            JOptionPane.showMessageDialog(view, response.getMessage(), "Errore di Accesso", JOptionPane.ERROR_MESSAGE);
        }
    }
}