package View;

import Business.UtenteBusiness;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DialogPrestiti extends JDialog
{
    //parent è la finestra da cui viene aperto il dialogo, modal indica se il dialogo deve essere modale o meno
        public DialogPrestiti(JFrame parent, int idUtente, String username) //modale significa che quando il dialogo è aperto, l'utente non può interagire con la finestra principale finché non chiude il dialogo
        {
            super(parent, "Prestiti Attivi "+ username, true); // Chiamata al costruttore della classe JDialog per inizializzare il dialogo con il parent, il titolo e la modalità
            setSize(500, 300);
            setLocationRelativeTo(parent); // Centra il dialogo rispetto alla finestra parent
            setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Quando si chiude il dialogo, viene distrutto e liberate le risorse, ma la finestra principale rimane aperta
            setLayout(new BorderLayout(10, 10)); // Imposta un layout con margini per una migliore estetica

            // Titolo interno
            JLabel lblTitolo = new JLabel("Prestiti in corso ", JLabel.CENTER);
            lblTitolo.setFont(new Font("Arial", Font.BOLD, 14));
            lblTitolo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            add(lblTitolo, BorderLayout.NORTH);

            TabellaPrestitiPanel tabellaPrestiti = new TabellaPrestitiPanel(UtenteBusiness.getInstance().getUtenteById(idUtente)); // Passiamo l'idUtente al pannello della tabella per filtrare i prestiti
            add(tabellaPrestiti, BorderLayout.CENTER);

            // Pulsante Chiudi
            JButton btnChiudi = new JButton("Chiudi");
            btnChiudi.addActionListener(e -> dispose());// Chiude il dialogo quando viene cliccato, liberando le risorse e tornando alla finestra principale
            JPanel pannelloBottone = new JPanel();
            pannelloBottone.add(btnChiudi);
            add(pannelloBottone, BorderLayout.SOUTH);

        }

}
