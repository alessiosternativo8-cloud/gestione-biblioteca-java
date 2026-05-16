package Controller;

import Model.Utente;
import View.TabellaPrestitiPanel;

import javax.swing.*;
import java.awt.event.ActionListener;

public class PrestitiListener implements ActionListener {
    private PrestitiController controller;
    private TabellaPrestitiPanel panel;
    private Utente utenteLoggato;


    public PrestitiListener(PrestitiController controller, TabellaPrestitiPanel panel, Utente utenteLoggato) {
        this.controller = controller;
        this.panel = panel;
        this.utenteLoggato = utenteLoggato;
    }

     @Override
    public void actionPerformed(java.awt.event.ActionEvent e)
    {
        int idPrestito = panel.getIDPrestitoSelezionato(); // Ottiene l'ID del libro selezionato dalla tabella
        if (idPrestito == -1) {
            JOptionPane.showMessageDialog(null, "Seleziona un prestito dalla tabella!");
            return;
        }

        int successo = controller.restituisciLibro(idPrestito); // Chiama il metodo del controller per salvare le modifiche

        if (successo == 0) {
            JOptionPane.showMessageDialog(null, "Errore durante l'aggiornamento del libro!");
            return;
        }
        else {
            JOptionPane.showMessageDialog(null, "Modifiche salvate con successo!");
            panel.popolaTabella(utenteLoggato.getIdUtente()); // Aggiorna la tabella per riflettere le modifiche salvate
            return;
        }

    }
}
