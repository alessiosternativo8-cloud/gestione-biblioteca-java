package View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import Business.PrestitoBusiness;
import Model.Utente;

public class TabellaPrestitiPanel extends JPanel {

    private JTable tabella;
    private DefaultTableModel model;
    private Utente utenteLoggato; // Riferimento all'utente loggato per applicare i filtri di visualizzazione


    // Il costruttore ora vuole l'utente che sta guardando la tabella
    public TabellaPrestitiPanel(Utente utenteLoggato)
    {
        this.utenteLoggato = utenteLoggato;
        setLayout(new BorderLayout(5, 5));

        // 1. Colonne della tabella prestiti
        String[] colonne = {"ID Prestito", "Titolo Libro"};

        // 2. Modello blindato al 100% (sola lettura)
        model = new DefaultTableModel(colonne, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabella = new JTable(model);
        tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabella.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(tabella);
        add(scrollPane, BorderLayout.CENTER);

        // Carichiamo i dati applicando il filtro sul ruolo
        popolaTabella(utenteLoggato.getIdUtente());
    }

    public void popolaTabella(int idUtente) {
        model.setRowCount(0); // Pulisce la tabella

        List<Object[]> prestitiUtente = PrestitoBusiness.getInstance().getPrestitiAttiviPerUtente(idUtente); // Ottiene i prestiti attivi per l'utente loggato

        for (Object[] riga : prestitiUtente)
        {
            model.addRow(riga);
        }

        if(prestitiUtente.isEmpty()) {
            model.addRow(new Object[]{"Nessun prestito attivo", "-",});
        }
    }

    // Metodo pubblico utile per i controller per sapere quale riga è stata selezionata
    public int getIDPrestitoSelezionato() {
        int rigaSelezionata = tabella.getSelectedRow();
        if (rigaSelezionata != -1) // Se c'è una riga selezionata
        {
            return (int) model.getValueAt(rigaSelezionata, 0);
        }
        return -1;
    }


    public JTable getTabella() {
        return tabella;
    }
}