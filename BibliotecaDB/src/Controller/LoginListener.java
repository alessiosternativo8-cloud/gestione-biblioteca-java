package Controller;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginListener implements ActionListener {

    private JTextField userField; // Campo di testo per l'username
    private JPasswordField passField; // Campo di testo per la password (usa JPasswordField per sicurezza)
    private LoginController controller; // Riferimento al controller che gestisce la logica del login

    // Il costruttore riceve i componenti grafici per leggerne il testo e il controller a cui delegare
    public LoginListener(JTextField userField, JPasswordField passField, LoginController controller) {
        this.userField = userField;
        this.passField = passField;
        this.controller = controller;
    }

    // Questo metodo viene chiamato quando l'utente preme il pulsante di login
    @Override
    public void actionPerformed(ActionEvent e) {
        // Estraiamo i dati inseriti dall'utente
        String username = userField.getText();
        String password = new String(passField.getPassword()); // Converte l'array di char in String
        //perchè JPasswordField restituisce un array di char per motivi di sicurezza, così la password non rimane in memoria come stringa immutabile

        // Passiamo la palla al controller
        controller.gestisciLogin(username, password);
    }
}