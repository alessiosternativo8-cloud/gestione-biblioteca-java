package Controller;

import Business.AutoreBusiness;
import Business.LibroBusiness;
import Model.Autore;
import Model.Libro;
import View.AdminWindow;

import javax.swing.*;

public class AddLibriController {
    private AdminWindow view;

    public AddLibriController(AdminWindow view) {
        this.view = view;
    }

    // Qui puoi aggiungere metodi per gestire l'aggiunta di libri
    public int aggiungiLibro(String titolo, String nomeAutore, String trama, int numeroCopie)
    {
        // Validazione dei campi
        if (titolo.isEmpty() || nomeAutore.isEmpty() || trama.isEmpty())
        {   // Se uno dei campi è vuoto, mostra un messaggio di errore e ritorna
            JOptionPane.showMessageDialog(view, "Tutti i campi sono obbligatori!", "Errore", JOptionPane.ERROR_MESSAGE);
            return 0; // Esci dal metodo senza fare nulla
        }

        if (AutoreBusiness.getInstance().getAutoreByNome(nomeAutore) == null)// Se l'autore non esiste già, lo aggiungiamo
        {
            AutoreBusiness.getInstance().aggiungiAutore(nomeAutore, "nessun dato sull'autore");
        }

        Autore autore = AutoreBusiness.getInstance().getAutoreByNome(nomeAutore);
        Libro libro = new Libro(titolo, autore, numeroCopie, trama);

        int successo = LibroBusiness.getInstance().inserisciLibro(libro);
        if (successo == 1) {
            JOptionPane.showMessageDialog(view, "Libro aggiunto con successo!", "Conferma", JOptionPane.INFORMATION_MESSAGE); // Se l'inserimento è riuscito, mostra un messaggio di conferma
            // Qui potresti voler resettare i campi della view o aggiornare le tabelle
            // view.resetCampi(); // Se hai un metodo per resettare i campi nella tua AdminWindow
        } else {
            JOptionPane.showMessageDialog(view, "Errore durante l'inserimento nel database.", "Errore", JOptionPane.ERROR_MESSAGE);
        }
        return 1;
    }


}
