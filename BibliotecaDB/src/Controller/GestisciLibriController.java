package Controller;

import Business.LibroBusiness;
import Business.PrestitoBusiness;


import javax.swing.*;

public class GestisciLibriController {
    private JFrame view;

    public GestisciLibriController(JFrame view) {
        this.view = view;
    }

        public int salvaModifiche(int idLibro, int disponibilita)
        {
            if (disponibilita <= 0) {
                return 0; // Valore non valido, non aggiornare
            }
            LibroBusiness.getInstance().aggiornaDisponibilita(idLibro, disponibilita);
            return 1;
        }

        public int eliminaLibro(int idLibro)
        {
            return LibroBusiness.getInstance().eliminaLibro(idLibro);// Ritorna 1 se l'eliminazione è avvenuta con successo, 0 se c'è stato un errore, -1 se il libro è attualmente in prestito
        }

        public int richiestaPrestito(int idLibro, int idUtente)
        {
            if (LibroBusiness.getInstance().verificaDisponibilita(idLibro))
            {
                if (PrestitoBusiness.getInstance().controlloLibroInPrestito(idLibro, idUtente) == 1) {
                    return -1; // Il libro è già in prestito all'utente
                }
                LibroBusiness.getInstance().prendiInPrestitoLibro(idLibro, idUtente);
                return 1;
            }

            return 0; // Il libro non è disponibile per il prestito

        }


}
