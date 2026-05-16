package Controller;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddLibriListener implements ActionListener {

    private JTextField txtTitolo, txtAutore; // Componenti per inserire il titolo e l'autore del libro
    private JTextArea txtTrama; // Componente per inserire la trama del libro
    private JSpinner spinnerCopie; // Componente per selezionare il numero di copie del libro
    private AddLibriController controller; // Riferimento al controller che gestisce la logica dell'aggiunta dei libri

    public AddLibriListener(JTextField titolo, JTextField autore, JTextArea trama, JSpinner copie, AddLibriController c) {
        this.txtTitolo = titolo;
        this.txtAutore = autore;
        this.txtTrama = trama;
        this.spinnerCopie = copie;
        this.controller = c;
    }

    @Override // Questo metodo viene chiamato quando l'utente preme il pulsante per aggiungere un libro
    public void actionPerformed(ActionEvent e)
    {   // Estraiamo i dati inseriti dall'utente, rimuovendo eventuali spazi bianchi all'inizio e alla fine
        String titolo = txtTitolo.getText().trim(); // Rimuove spazi bianchi all'inizio e alla fine del titolo//
        String autore = txtAutore.getText().trim();
        String trama = txtTrama.getText().trim();
        int copie = (Integer) spinnerCopie.getValue(); // Ottiene il valore selezionato dallo spinner e lo converte in int

        int successo = controller.aggiungiLibro(titolo, autore, trama, copie); // Passa i dati al controller per gestire l'aggiunta del libro

        if (successo == 1) { // Se l'aggiunta è riuscita, pulisce i campi per un nuovo inserimento
            pulisciCampi();
        }
    }

    private void pulisciCampi() {
        txtTitolo.setText("");
        txtAutore.setText("");
        txtTrama.setText("");
        // Se usi uno JSpinner, lo riporti al valore minimo (es. 1)
        spinnerCopie.setValue(1);

        // Opzionale: riporta il cursore sul primo campo per un nuovo inserimento
        txtTitolo.requestFocus();
    }
}
