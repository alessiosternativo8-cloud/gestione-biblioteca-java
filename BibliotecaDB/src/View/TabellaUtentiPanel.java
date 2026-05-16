package View;

import Business.UtenteBusiness;
import Model.Utente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TabellaUtentiPanel extends JPanel
{
    private JTable tabella;
    private DefaultTableModel model;

    public TabellaUtentiPanel(String ruolo)
    {
        setLayout(new BorderLayout(5, 5));

        String[] colonne = new String[]{"ID Utente", "Username", "Nome"};

        // Creazione del modello blindato al 100% (sola lettura)
        model = new DefaultTableModel(colonne, 0)  // 0 righe iniziali, le aggiungeremo dopo con i dati reali
        {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Nessuna cella è modificabile
            }
        };

        // 3. Creiamo la tabella con questo modello
        tabella = new JTable(model); // La tabella ora è collegata al modello che abbiamo definito sopra
        tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Permettiamo di selezionare solo una riga alla volta
        tabella.setRowHeight(25); // Righe leggermente più alte e leggibili

        // Inseriamo la tabella in uno scroll pane per gestire tanti libri e avere le barre di scorrimento
        JScrollPane scrollPane = new JScrollPane(tabella);
        add(scrollPane, BorderLayout.CENTER);

        popolaTabella(ruolo);
    }

    public void popolaTabella(String ruolo) {
        model.setRowCount(0); // Pulisce la tabella

        List<Utente> utentiClienti = UtenteBusiness.getInstance().getUtentiByRuolo(ruolo);

        for (Utente u : utentiClienti)
        {
            Object[] riga = {u.getIdUtente(), u.getUsername(), u.getNome()};
            model.addRow(riga);
        }
    }

    // Restituisce l'ID dell'utente selezionato
    public int getIDUtenteSelezionato() {
        int rigaSelezionata = tabella.getSelectedRow();
        if (rigaSelezionata != -1) {
            return (int) model.getValueAt(rigaSelezionata, 0); // La colonna 0 contiene l'ID Utente
        }
        return -1;
    }

    public String getUsernameUtenteSelezionato() {
        int rigaSelezionata = tabella.getSelectedRow();
        if (rigaSelezionata != -1) {
            return (String) model.getValueAt(rigaSelezionata, 1); // La colonna 1 contiene l'Username
        }
        return null;
    }

    // Metodo per restituire la tabella (utile per i listener che devono interagire con essa)
    public JTable getTabella() {
        return this.tabella;
    }



}
