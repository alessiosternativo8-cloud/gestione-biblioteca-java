package View;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import Controller.*;
import Model.Utente;

public class AdminWindow extends JFrame {

    private Utente adminLoggato;
    private AddLibriController addLibriController;
    private GestisciLibriController gestisciLibriController;
    private TabellaLibriPanel tabellaPanel; // Riferimento alla tabella dei libri per poterla aggiornare dopo le modifiche
    private TabellaUtentiPanel tabellaClienti; // Riferimento alla tabella degli utenti per poterla aggiornare dopo le modifiche

    // Costruttore della finestra Admin, che riceve l'utente admin loggato come parametro
    public AdminWindow(Utente admin) {
        this.adminLoggato = admin;
        this.addLibriController = new AddLibriController(this); // Inizializziamo il controller per la gestione dell'aggiunta dei libri
        this.gestisciLibriController = new GestisciLibriController(this); // Inizializziamo il controller per la gestione dei libri esistenti

        // 1. Impostazioni Finestra (Più grande)
        setTitle("Biblioteca - " + admin.getNome());
        setSize(900, 650); // Dimensioni più grandi per l'Admin, che ha più funzionalità da gestire
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Chiude l'app quando si chiude la finestra
        setLocationRelativeTo(null); // null = Centra sullo schermo

        // 2. Creazione dei Tab (Schede)
        JTabbedPane tabbedPane = new JTabbedPane(); // Contenitore per le schede

        // Aggiungiamo le tre schede richieste
        tabbedPane.addTab("Gestione Biblioteca", creaPannelloGestioneLibri()); // Tab 1: Elenco libri con modifica disponibilità e cancellazione
        tabbedPane.addTab("Aggiungi Libro", creaPannelloAggiuntaLibri()); // Tab 2: Aggiunta di nuovi libri
        tabbedPane.addTab("Utenti Registrati", creaPannelloGestioneUtenti()); // Tab 3: Gestione Utenti registrati
       // tabbedPane.addTab("Visualizza Prestiti Attivi", creaPannelloVisualizzaPrestiti()); // Tab 4: Visualizza prestiti attivi in biblioteca (con possibilità di filtrare per utente o libro)

        add(tabbedPane, BorderLayout.CENTER); // Aggiungiamo il tabbedPane al centro della finestra

        // Barra di stato in basso
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBorder(BorderFactory.createEtchedBorder()); // Bordo per distinguere la barra di stato
        statusBar.add(new JLabel("Ruolo: Amministratore | Sessione attiva"));
        add(statusBar, BorderLayout.SOUTH);

        // Pulsante per richiedere un prestito del libro selezionato
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnLogout = new JButton("Logout");
        logoutPanel.add(btnLogout);
        add(logoutPanel, BorderLayout.SOUTH);
        // Colleghiamo il LogoutListener passando 'this' (cioè il JFrame corrente)
        LogoutListener logoutListener = new LogoutListener(this);
        btnLogout.addActionListener(logoutListener);

        tabbedPane.addChangeListener(e -> {
            int tabSelezionato = tabbedPane.getSelectedIndex();
            if (tabSelezionato == 0) {
                // Se l'utente si sposta sul Tab Libri (Indice 0), ricarichiamo il catalogo
                tabellaPanel.popolaTabella();
            } else if (tabSelezionato == 2) {
                tabellaClienti.popolaTabella("C");
            }
        });

        setVisible(true);// Rende la finestra visibile dopo aver aggiunto tutti i componenti
    }

    // TAB 1: Elenco libri
    private JPanel creaPannelloGestioneLibri() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Elenco Libri", JLabel.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel, BorderLayout.NORTH);

        // --- APPLICAZIONE COMPONENTE UNICO ---
        // Istanziamo la nostra tabella intelligente dicendo che siamo AMMINISTRATORI (true)
        this.tabellaPanel = new TabellaLibriPanel(true, this.adminLoggato); // Passiamo true per indicare che vogliamo la versione admin della tabella, e l'utente loggato per eventuali filtri o personalizzazioni
        panel.add(tabellaPanel, BorderLayout.CENTER);

        // 2. Creiamo il listener dal package controller/listener e lo colleghiamo alla tabella dei libri
        InfoMouseListener mouseListener = new InfoMouseListener(tabellaPanel);
        tabellaPanel.getTabella().addMouseListener(mouseListener);

        // Pulsanti di azione in basso
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // Pannello per i pulsanti, allineati a destra

        JButton btnSalva = new JButton("Salva Modifiche");
        btnSalva.setActionCommand("Salva Modifiche"); // Impostiamo il comando per identificare l'azione

        JButton btnElimina = new JButton("Elimina Libro Selezionato");
        btnElimina.setActionCommand("Elimina Libro Selezionato"); // Impostiamo il comando per identificare l'azione

        actionPanel.add(btnSalva);
        actionPanel.add(btnElimina);
        panel.add(actionPanel, BorderLayout.SOUTH);

        GestiscLibriListener listener = new GestiscLibriListener(gestisciLibriController, tabellaPanel, this.adminLoggato);
        btnSalva.addActionListener(listener);
        btnElimina.addActionListener(listener);

        return panel;
    }

    // TAB 2: Aggiunta di nuovi libri
    private JPanel creaPannelloAggiuntaLibri() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        GridBagConstraints gbc = new GridBagConstraints(); // Per posizionare i componenti in modo flessibile
        gbc.insets = new Insets(10, 10, 10, 10); // Spaziatura tra i componenti
        gbc.fill = GridBagConstraints.HORIZONTAL; // I componenti si espandono orizzontalmente
        //gbc.anchor = GridBagConstraints.NORTHWEST; // Allineamento a sinistra in alto

        // --- 1. TITOLO ---
        gbc.gridx = 0; gbc.gridy = 0; // Posizione del primo campo (colonna 0, riga 0)
        panel.add(new JLabel("Titolo:"), gbc);

        gbc.gridx = 1; // Stessa riga del titolo, colonna 1
        JTextField txtTitolo = new JTextField(30);
        panel.add(txtTitolo, gbc);

        // --- 2. AUTORE ---
        gbc.gridx = 0; gbc.gridy = 1; // Nuova riga per l'autore
        panel.add(new JLabel ("Autore:"), gbc);

        gbc.gridx = 1; // Stessa riga dell'autore, colonna 1
        JTextField txtAutore = new JTextField(30);
        panel.add(txtAutore, gbc);


        // --- 3. TRAMA (JTextArea con ScrollPane) ---
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Trama:"), gbc);

        gbc.gridx = 1;
        JTextArea txtTrama = new JTextArea(6, 25);
        txtTrama.setLineWrap(true);       // Va a capo automaticamente a fine riga
        txtTrama.setWrapStyleWord(true);  // Spezza la riga solo tra una parola e l'altra
        JScrollPane scrollTrama = new JScrollPane(txtTrama); // Aggiunge le barre di scorrimento
        panel.add(scrollTrama, gbc);


        // --- 4. NUMERO COPIE ---
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Numero Copie:"), gbc);

        gbc.gridx = 1;
        // Spinner per il numero di copie (da 1 a 100)
        JSpinner spinnerCopie = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        panel.add(spinnerCopie, gbc);

        // --- 5. BOTTONE SALVA ---
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2; // Occupa entrambe le colonne
        gbc.insets = new Insets(30, 10, 10, 10);
        JButton btnInserisci = new JButton("Aggiungi Libro alla Biblioteca");  // Testo più descrittivo
        btnInserisci.setFont(new Font("Arial", Font.BOLD, 14)); // Font più grande e in grassetto per evidenziare l'azione importante
        btnInserisci.setPreferredSize(new Dimension(0, 40)); // Altezza fissa, larghezza che si adatta al pannello
        panel.add(btnInserisci, gbc);

        // Aggiungiamo l'ascoltatore al pulsante, passando i campi di input e il controller
        AddLibriListener listener = new AddLibriListener(txtTitolo, txtAutore, txtTrama, spinnerCopie, this.addLibriController);
        btnInserisci.addActionListener(listener);

        return panel;
    }

    // TAB 3: Visualizza Utenti registrati e prestiti attivi
    private JPanel creaPannelloGestioneUtenti() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Utenti Iscritti", JLabel.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);

        // Tabella Utenti
        this.tabellaClienti = new TabellaUtentiPanel("C"); // Passiamo "C" per indicare che vogliamo solo i clienti
        panel.add(tabellaClienti, BorderLayout.CENTER);

        // 2. Creiamo il listener dal package controller/listener e lo colleghiamo
        UtentiTabellaMouseListener mouseListener = new UtentiTabellaMouseListener(tabellaClienti);
        tabellaClienti.getTabella().addMouseListener(mouseListener);

        return panel;
    }


    /*
    // Metodo d'appoggio per creare il pannello dei prestiti nell'Admin
    private JPanel creaPannelloVisualizzaPrestiti() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Registro dei prestiti attivi in biblioteca", JLabel.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);

        // --- PASSIAMO L'ADMIN LOGGATO ---
        TabellaPrestitiPanel tabellaPrestiti = new TabellaPrestitiPanel(this.adminLoggato);
        panel.add(tabellaPrestiti, BorderLayout.CENTER);
        // ---------------------------------

        return panel; // Ritorna il pannello completo da inserire nella scheda del tabbedPane
    }*/
}
