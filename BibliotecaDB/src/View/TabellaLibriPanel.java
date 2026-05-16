package View;

import Business.LibroBusiness;
import Model.Libro;
import Model.Utente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Questo pannello mostra una tabella di libri, con colonne diverse a seconda se l'utente è un amministratore o un cliente
public class TabellaLibriPanel extends JPanel {

    private JTable tabella;
    private DefaultTableModel model; // Modello della tabella che gestisce i dati e le colonne
    private boolean isAmministratore; // Variabile per sapere se l'utente è admin o cliente, da passare al costruttore
    private Utente utenteLoggato;

    public TabellaLibriPanel(boolean isAmministratore, Utente utenteLoggato) {
        this.isAmministratore = isAmministratore;
        this.utenteLoggato = utenteLoggato;
        setLayout(new BorderLayout(5, 5)); // Layout con margini per una migliore estetica

        // 1. Definiamo le colonne in base al ruolo
        String[] colonne;
        if (isAmministratore) {
            // L'admin vede anche l'ID del database per poter fare modifiche precise
            colonne = new String[]{"ID", "Titolo", "Autore", "Disponibilità"};
        } else {
            // Il cliente vede solo le info utili alla lettura
            colonne = new String[]{"Titolo", "Autore", "Disponibilità"};
        }

        // 2. Creiamo il modello della tabella personalizzato per i permessi
        model = new DefaultTableModel(colonne, 0)  // 0 righe iniziali, le aggiungeremo dopo con i dati reali
        {
            // Override del metodo per rendere modificabile SOLO la colonna delle copie se è admin
            @Override
            public boolean isCellEditable(int row, int column)  // Questo metodo dice se una cella è modificabile o no
            {
                // Se è admin, permettiamo di modificare DIRETTAMENTE nella tabella la colonna delle copie (colonna indice 3)
                if (isAmministratore && column == 3) // Solo per l'admin e solo per la colonna delle copie
                {
                    return true;
                }
                // Il cliente non può MAI modificare le celle scrivendoci dentro
                return false;
            }

            // Definiamo i tipi di dati per colonna (utile per ordinamenti e grafiche)
            @Override
            public Class<?> getColumnClass(int columnIndex) // Questo metodo dice di che tipo sono i dati in ogni colonna
            {
                if (isAmministratore && columnIndex == 3) // Se è admin e siamo nella colonna delle copie
                {
                    // Per l'admin, la colonna delle copie è di tipo Integer (numerico)
                    return Integer.class; // Questo permette di avere un editor numerico e ordinamenti corretti per i numeri
                }
                return Object.class; // Per le altre colonne usiamo Object (stringhe o altro) che è il tipo più generico
            }
        };

        // 3. Creiamo la tabella con questo modello
        tabella = new JTable(model); // La tabella ora è collegata al modello che abbiamo definito sopra
        tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Permettiamo di selezionare solo una riga alla volta
        tabella.setRowHeight(25); // Righe leggermente più alte e leggibili

        // Inseriamo la tabella in uno scroll pane per gestire tanti libri e avere le barre di scorrimento
        JScrollPane scrollPane = new JScrollPane(tabella);
        add(scrollPane, BorderLayout.CENTER);// Aggiungiamo lo scroll pane al centro del pannello

        // Carichiamo dei dati di prova (poi questa lista arriverà dal DB!)
        popolaTabella(); // Questo metodo è solo per testare la tabella, poi lo sostituiremo con i dati reali presi dal database tramite il controller
    }

    // Metodo per svuotare e ripopolare la tabella con nuovi dati
    public void popolaTabella() {
        model.setRowCount(0);// Prima svuotiamo la tabella, così se chiamiamo questo metodo più volte non si accumulano i dati

        List<Libro> catalogoLibri = LibroBusiness.getInstance().getCatalogoCompleto();


            for (Libro l : catalogoLibri) {
            if (isAmministratore) {
                // L'admin vede ID e numero esatto di copie
                model.addRow(new Object[]{
                        l.getIdLibro(),
                        l.getTitolo(),
                        l.getAutore().getNome(), // Recupera il nome dall'oggetto Autore
                        l.isDisponibile()
                });
            } else {
                // Il cliente vede una stringa descrittiva
                String stato = l.isDisponibile() > 0 ? "Disponibile (" + l.isDisponibile() + ")" : "Esaurito"; // Se è disponibile mostra quante copie ci sono, altrimenti mostra "Esaurito"
                model.addRow(new Object[]{
                        l.getTitolo(),
                        l.getAutore().getNome(),
                        stato
                });
            }
        }
    }


    // Metodo pubblico utile per i controller per sapere quale riga è stata selezionata
    public int getIDLibroSelezionato() {
        int rigaSelezionata = tabella.getSelectedRow();
        if (rigaSelezionata != -1 && isAmministratore) {
            // Ritorna l'ID (colonna 0)
            return (int) model.getValueAt(rigaSelezionata, 0);
        }
        return -1;
    }


    // Metodo per ottenere i dati della riga selezionata (es. titolo)
    public String getTitoloSelezionato() {
        int rigaSelezionata = tabella.getSelectedRow();
        if (rigaSelezionata != -1) {
            // Se è admin il titolo è in colonna 1, se è cliente è in colonna 0
            int colonnaTitolo = isAmministratore ? 1 : 0;
            return (String) model.getValueAt(rigaSelezionata, colonnaTitolo);
        }
        return null;
    }

    public JTable getTabella() {
        return tabella;
    }

    // Metodo per sapere se l'utente è admin o cliente, utile per i controller che devono fare azioni diverse a seconda del ruolo
    public boolean isAmministratore() {
        return this.isAmministratore;
    }

}