package Controller;

import Business.LibroBusiness;
import Business.PrestitoBusiness;
import Model.Prestito;

import javax.swing.*;

public class PrestitiController {
    private JFrame view ;

    public PrestitiController(JFrame view) {
        this.view = view;
    }

    public int restituisciLibro(int idPrestito)
    {
        Prestito prestito = PrestitoBusiness.getInstance().getPrestitoById(idPrestito);
        LibroBusiness.getInstance().restituisciLibro(prestito.getIdLibro());
        PrestitoBusiness.getInstance().eliminaPrestitoByLibro(prestito.getIdLibro());

        //JOptionPane.showMessageDialog(view, "Libro restituito con successo!", "Conferma", JOptionPane.INFORMATION_MESSAGE);
        return 1; // Ritorna 1 se la restituzione è riuscita, altrimenti ritorna 0 o un codice di errore
    }


}
