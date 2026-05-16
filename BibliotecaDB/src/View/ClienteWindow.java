package View;

import javax.swing.*;
import java.awt.*;

import Controller.*;
import Model.Utente;

public class ClienteWindow extends JFrame {

    private Utente clienteLoggato;
    private GestisciLibriController gestisciLibriController;
    private  TabellaPrestitiPanel tabellaPrestiti;
    private TabellaLibriPanel tabellaPanel;


    public ClienteWindow(Utente utente) {
        this.clienteLoggato = utente;
        this.gestisciLibriController = new GestisciLibriController(this); // Inizializziamo il controller per la gestione dei libri esistenti


        // 1. Impostazioni Finestra (Più grande)
        setTitle("Biblioteca - Area Personale di: " + utente.getNome());
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 2. Creazione dei Tab (Schede)
        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("I Miei Prestiti Attivi", creaPannelloPrestitiPersonali());
        tabbedPane.addTab("Sfoglia Catalogo & Prendi in Prestito", creaPannelloCatalogo());

        // Aggiungiamo un listener per aggiornare i dati quando l'utente cambia tab
        tabbedPane.addChangeListener(e -> {
            int tabSelezionato = tabbedPane.getSelectedIndex();
            if (tabSelezionato == 0) {
                // Se l'utente si sposta sul Tab Libri (Indice 0), ricarichiamo il catalogo
                tabellaPrestiti.popolaTabella(clienteLoggato.getIdUtente());
            } else if (tabSelezionato == 1) {
                // Se si sposta sul Tab Prestiti (Indice 1), aggiorniamo i prestiti
                tabellaPanel.popolaTabella();
            }
        });

        add(tabbedPane, BorderLayout.CENTER);

        // Barra di stato
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        statusBar.add(new JLabel("Loggato come Cliente | Lettore autorizzato"));
        add(statusBar, BorderLayout.SOUTH);

        // Pulsante per richiedere un prestito del libro selezionato
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnLogout = new JButton("Logout");
        logoutPanel.add(btnLogout);
        add(logoutPanel, BorderLayout.SOUTH);
        // Colleghiamo il LogoutListener passando 'this' (cioè il JFrame corrente)
        LogoutListener logoutListener = new LogoutListener(this);
        btnLogout.addActionListener(logoutListener);

        setVisible(true);
    }

    // TAB 1: Libri che l'utente ha attualmente in prestito
    private JPanel creaPannelloPrestitiPersonali() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("I tuoi libri attualmente in lettura", JLabel.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);

        // --- PASSIAMO L'UTENTE LOGGATO ---
        // Avendo salvato "clienteLoggato" nel costruttore di ClienteWindow, lo passiamo qui
        this.tabellaPrestiti = new TabellaPrestitiPanel(this.clienteLoggato);
        panel.add(tabellaPrestiti, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // Qui potremmo aggiungere pulsanti per rinnovare il prestito, restituire un libro, ecc.
        JButton btnRestituisciPrestito = new JButton("Restitusci Libro");
        actionPanel.add(btnRestituisciPrestito);
        panel.add(actionPanel, BorderLayout.SOUTH);

        PrestitiListener listener = new PrestitiListener(new PrestitiController(this), tabellaPrestiti, this.clienteLoggato);
        btnRestituisciPrestito.addActionListener(listener);

        return panel;
    }

    // TAB 2: Catalogo generale con possibilità di prendere in prestito
    private JPanel creaPannelloCatalogo() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Sfoglia il Catalogo dei Libri", JLabel.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);

        // --- APPLICAZIONE COMPONENTE UNICO ---
        // Istanziamo la stessa identica tabella dicendo che siamo CLIENTI (false)
        this.tabellaPanel = new TabellaLibriPanel(false, this.clienteLoggato); // Passiamo false per indicare che vogliamo la versione cliente della tabella, e l'utente loggato per eventuali filtri o personalizzazioni
        panel.add(tabellaPanel, BorderLayout.CENTER);

        // 2. Creiamo il listener dal package controller/listener e lo colleghiamo alla tabella dei libri
        InfoMouseListener mouseListener = new InfoMouseListener(tabellaPanel);
        tabellaPanel.getTabella().addMouseListener(mouseListener);


        // Pulsante per richiedere un prestito del libro selezionato
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnRichiediPrestito = new JButton("Richiedi Prestito");
        btnRichiediPrestito.setActionCommand("richiestaPrestito"); // Impostiamo il comando per identificare l'azione
        actionPanel.add(btnRichiediPrestito);
        panel.add(actionPanel, BorderLayout.SOUTH);

        GestiscLibriListener listener = new GestiscLibriListener(gestisciLibriController, tabellaPanel, this.clienteLoggato);
        btnRichiediPrestito.addActionListener(listener);

        return panel;
    }
}