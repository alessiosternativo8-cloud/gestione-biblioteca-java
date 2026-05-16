package Controller;

import View.TabellaLibriPanel;
import Business.LibroBusiness; // O il tuo pacchetto Business/DAO
import Business.AutoreBusiness;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class InfoMouseListener extends MouseAdapter {

    private TabellaLibriPanel panel;

    public InfoMouseListener(TabellaLibriPanel panel) {
        this.panel = panel;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Intercettiamo il doppio click sinistro
        if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {

            JTable tabella = panel.getTabella();
            int rigaSelezionata = tabella.getSelectedRow();
            int colonnaCliccata = tabella.columnAtPoint(e.getPoint()); // Capisce quale colonna è stata cliccata

            if (rigaSelezionata == -1) return; // Nessuna riga selezionata, non facciamo nulla

            // Avendo l'ID possiamo fare query precise sul DB
            int idLibro = panel.getIDLibroSelezionato();

            // ATTENZIONE: Se l'utente è Cliente, non abbiamo l'ID in colonna 0.
            // Se il tuo getIDLibroSelezionato() restituisce -1 per il cliente, recuperiamo l'id tramite il titolo.
            String titolo = panel.getTitoloSelezionato();

            // Identifichiamo cosa è stato cliccato in base al Ruolo (le colonne cambiano!)
            boolean isAdmin = panel.isAmministratore(); // Crea questo getter nel tuo panel se manca

            if (isAdmin) {
                // Admin: [0: ID, 1: Titolo, 2: Autore, 3: Copie]
                if (colonnaCliccata == 1) {
                    mostraTrama(idLibro, titolo);
                } else if (colonnaCliccata == 2) {
                    mostraBiografiaDaLibro(idLibro, (String) tabella.getValueAt(rigaSelezionata, 2));
                }
            } else {
                // Cliente: [0: Titolo, 1: Autore, 2: Stato]
                if (colonnaCliccata == 0) {
                    mostraTramaDaTitolo(titolo);
                } else if (colonnaCliccata == 1) {
                    mostraBiografiaDaAutore((String) tabella.getValueAt(rigaSelezionata, 1));
                }
            }
        }
    }

    // --- METODI DI SUPPORTO PER MOSTRARE I POP-UP ---

    private void mostraTrama(int idLibro, String titolo) {
        // Chiedi al business la trama partendo dall'ID
        String trama = LibroBusiness.getInstance().getLibroByID(idLibro).getTrama();
        mostraFinestraTesto("Trama di: " + titolo, trama);
    }

    private void mostraTramaDaTitolo(String titolo) {
        String trama = LibroBusiness.getInstance().getLibroByTitolo(titolo).getTrama();
        mostraFinestraTesto("Trama di: " + titolo, trama);
    }

    private void mostraBiografiaDaLibro(int idLibro, String nomeAutore) {
        String biografia = AutoreBusiness.getInstance().getAutoreByNome(nomeAutore).getBiografia();
        mostraFinestraTesto("Biografia di: " + nomeAutore, biografia);
    }

    private void mostraBiografiaDaAutore(String nomeAutore) {
        String biografia = AutoreBusiness.getInstance().getAutoreByNome(nomeAutore).getBiografia();
        mostraFinestraTesto("Biografia di: " + nomeAutore, biografia);
    }

    // Metodo comodo per mostrare un testo lungo dentro un'area scorrevole
    private void mostraFinestraTesto(String titoloFinestra, String testo) {
        if (testo == null || testo.trim().isEmpty()) {
            testo = "Nessuna informazione disponibile.";
        }

        JTextArea textArea = new JTextArea(10, 30);
        textArea.setText(testo);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        JOptionPane.showMessageDialog(panel, scrollPane, titoloFinestra, JOptionPane.INFORMATION_MESSAGE);
    }
}