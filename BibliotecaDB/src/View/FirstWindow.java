package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import Controller.LoginController;
import Controller.LoginListener;

import Business.PathOS.PercorsoFactoryProvider;

public class FirstWindow extends JFrame {

    private JPanel centerPanel;
    private JPanel southPanel;
    private JButton initialLoginButton;
    private LoginController controller; // Campo per il controller, che sarà inizializzato nel costruttore

    public FirstWindow() {
        // Inizializziamo il controller passando la finestra stessa (per permettergli di interagire con la UI)
        this.controller = new LoginController(this);
        // 1. Impostazioni base
        setTitle("Biblioteca - Login");
        setSize(450, 600); // Leggermente più grande per far stare i campi bene
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 2. Pannello Centrale (Logo che rimane sempre)
        centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 50, 10, 50));

        // Caricamento Immagine (tua procedura)
        String[] cartelle = {"IdeaProjects", "Biblioetca", "img"};
        String path = PercorsoFactoryProvider.getFactory().indirizzo(cartelle);
        String name = "logo.png";

        // Proviamo a caricare l'immagine, se fallisce mostriamo un'emoji di errore
        try {
            File filePath = new File(path, name);
            BufferedImage bufferedImage = ImageIO.read(filePath);
            Image image = bufferedImage.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            JLabel picture = new JLabel(new ImageIcon(image));
            picture.setAlignmentX(Component.CENTER_ALIGNMENT);
            centerPanel.add(picture);
        } catch (IOException e) {
            JLabel errorLabel = new JLabel("📚");
            errorLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 70));
            errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            centerPanel.add(errorLabel);
        }

        // Spazio tra il logo e il testo di benvenuto
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel welcomeLabel = new JLabel("Biblioteca Comunale", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(welcomeLabel);

        add(centerPanel, BorderLayout.CENTER);

        // 3. Pannello Inferiore (Contiene il bottone iniziale, poi sarà sostituito dai campi di login)
        southPanel = new JPanel();
        southPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 40, 10));

        // Bottone iniziale
        initialLoginButton = new JButton("Accedi");
        initialLoginButton.setFont(new Font("Arial", Font.PLAIN, 16));
        initialLoginButton.setPreferredSize(new Dimension(180, 45));

        southPanel.add(initialLoginButton); // Aggiungiamo il bottone iniziale
        add(southPanel, BorderLayout.SOUTH); // Aggiungiamo il pannello inferiore alla finestra

        // 4. Azione del bottone: Trasformazione della UI
        initialLoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                mostraCampiLogin();
            }
        });

        setVisible(true);
    }

    // Metodo che "trasforma" l'interfaccia
    private void mostraCampiLogin() {
        southPanel.removeAll(); // Rimuoviamo il bottone iniziale

        // Aggiungiamo un po' di spazio tra il logo e i campi
        centerPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Rettangolino Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField userField = new JTextField(); // Campo testo per username
        userField.setMaximumSize(new Dimension(300, 35));

        // Rettangolino Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPasswordField passField = new JPasswordField(); // Campo password per nascondere i caratteri
        passField.setMaximumSize(new Dimension(300, 35));

        // Aggiungiamo i campi al pannello centrale
        centerPanel.add(userLabel); // Aggiungiamo l'etichetta username
        centerPanel.add(userField); // Aggiungiamo il campo username
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15))); // Spazio tra i campi
        centerPanel.add(passLabel); // Aggiungiamo l'etichetta password
        centerPanel.add(passField); // Aggiungiamo il campo password

        // Nuovo Bottone per entrare
        JButton loginConfirmButton = new JButton("Entra");
        loginConfirmButton.setPreferredSize(new Dimension(150, 40));
        southPanel.add(loginConfirmButton); // Aggiungiamo il nuovo bottone al pannello inferiore

        // --- COLLEGAMENTO ARCHITETTURALE ---
        // Istanziamo il listener passandogli i campi e il controller della finestra
        LoginListener ascoltatore = new LoginListener(userField, passField, this.controller); // Il controller è un campo della classe, che deve essere inizializzato da chi crea la finestra
        loginConfirmButton.addActionListener(ascoltatore);
        // ------------------------------------

        // Aggiorna la grafica in tempo reale
        centerPanel.revalidate();
        centerPanel.repaint();
        southPanel.revalidate();
        southPanel.repaint();
    }
}