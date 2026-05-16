package Controller;

import Business.LibroBusiness;
import Model.Utente;
import View.TabellaLibriPanel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GestiscLibriListener implements ActionListener
{
    private GestisciLibriController controller;
    private TabellaLibriPanel panel;
    private Utente utenteLoggato;


    public GestiscLibriListener(GestisciLibriController controller, TabellaLibriPanel panel, Utente utenteLoggato){
        this.controller = controller;
        this.panel = panel;
        this.utenteLoggato = utenteLoggato;
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        String cmd = e.getActionCommand(); // Ottiene il comando associato all'evento (ad esempio, il testo del pulsante)

        if (cmd.equals("Salva Modifiche"))
        {
            // FORZA LA FINE DELL'EDITING poichè se l'utente ha modificato il numero di copie disponibili ma non ha premuto "Invio" o non ha cliccato fuori dalla cella, le modifiche non vengono salvate. Forzando la fine dell'editing, si assicura che tutte le modifiche vengano catturate e salvate correttamente.
            if (panel.getTabella().isEditing()) // Controlla se la tabella è attualmente in modalità di editing
            {
                panel.getTabella().getCellEditor().stopCellEditing(); // Se è in modalità di editing, forza la fine dell'editing per salvare i dati inseriti
            }
            int idLibro = panel.getIDLibroSelezionato(); // Ottiene l'ID del libro selezionato dalla tabella
            if (idLibro == -1) {
                JOptionPane.showMessageDialog(null, "Seleziona un libro dalla tabella!");
                return;// Se non è stato selezionato alcun libro, mostra un messaggio di errore e interrompe l'esecuzione del metodo
            }
            int riga = panel.getTabella().getSelectedRow(); // Ottiene la riga selezionata nella tabella
            int nuoveCopie = (int) panel.getTabella().getValueAt(riga, 3); // Ottiene il valore della colonna "Disponibilità" (colonna 3) per la riga selezionata
            int successo = controller.salvaModifiche(idLibro, nuoveCopie); // Chiama il metodo del controller per salvare le modifiche

            if (successo == 0) {
                JOptionPane.showMessageDialog(null, "Errore durante l'aggiornamento del libro!");
                return;
            }
                else {
                    JOptionPane.showMessageDialog(null, "Modifiche salvate con successo!");
                panel.popolaTabella(); // Aggiorna la tabella per riflettere le modifiche salvate

                return;
                }
        }

        else if (cmd.equals("Elimina Libro Selezionato"))
        {
            int idLibro = panel.getIDLibroSelezionato(); // Ottiene l'ID del libro selezionato dalla tabella
            if (idLibro == -1) {
                JOptionPane.showMessageDialog(null, "Seleziona un libro dalla tabella!");
                return;// Se non è stato selezionato alcun libro, mostra un messaggio di errore e interrompe l'esecuzione del metodo
            }
            int conferma = JOptionPane.showConfirmDialog(null, "Sei sicuro di voler eliminare questo libro?", "Conferma Eliminazione", JOptionPane.YES_NO_OPTION);
            if (conferma == JOptionPane.YES_OPTION) {
                int successo = controller.eliminaLibro(idLibro); // Chiama il metodo del controller per eliminare il libro
                if (successo == 0) {
                    JOptionPane.showMessageDialog(null, "Errore durante l'eliminazione del libro!");
                    return;
                }
                else if (successo == -1) {
                    JOptionPane.showMessageDialog(null, "Impossibile eliminare il libro: attualmente in prestito!");
                    return;
                }else {
                    JOptionPane.showMessageDialog(null, "Eliminazione avvenuta con successo!");
                    panel.popolaTabella(); // Aggiorna la tabella per riflettere le modifiche salvate

                    return;
                }
            }
        }
        else if (cmd.equals("richiestaPrestito"))
        {
            String titoloLibro = panel.getTitoloSelezionato(); // Ottiene il titolo del libro selezionato dalla tabella
            int idLibro = LibroBusiness.getInstance().getIdLibroByTitolo(titoloLibro); // Ottiene l'ID del libro in base al titolo selezionato
            if (idLibro == -1) {
                JOptionPane.showMessageDialog(null, "Seleziona un libro dalla tabella!");
                return;// Se non è stato selezionato alcun libro, mostra un messaggio di errore e interrompe l'esecuzione del metodo
            }

            int successo = controller.richiestaPrestito(idLibro, utenteLoggato.getIdUtente()); // Chiama il metodo del controller per richiedere il prestito del libro
            if (successo == 0) {
                JOptionPane.showMessageDialog(null, "Il libro non è disponibile per il prestito!");
                return;
            }
            else if (successo == -1) {
                JOptionPane.showMessageDialog(null, "Hai già in prestito questo libro!");
                return;
            }
            else {
                JOptionPane.showMessageDialog(null, "Richiesta di prestito inviata con successo!");
                panel.popolaTabella(); // Aggiorna la tabella per riflettere le modifiche salvate

                return;
            }
        }

    }
}
