//si occupa di tutta la logica business legata ai libri, ad esempio se un libro è disponibile o meno, se può essere noleggiato, etc.
package Business;

import DAO.LibroDAO;
import Model.Autore;
import Model.Libro;

import java.util.List;

public class LibroBusiness
{
    private static LibroBusiness instance;

    public static synchronized LibroBusiness getInstance()
    {
        if (instance == null)
            instance = new LibroBusiness();
        return instance;
    }

    private LibroBusiness(){}

    // Metodo business per ottenere i libri
    public List<Libro> getCatalogoCompleto()
    {
        return LibroDAO.getInstance().prendiTuttiILibri();
    }

    public boolean libroEsiste(String titolo) {
        List<Libro> catalogo = getCatalogoCompleto();
        for (Libro l : catalogo) {
            if (l.getTitolo().equalsIgnoreCase(titolo)) {
                return true;
            }
        }
        return false;
    }


    public int prendiInPrestitoLibro(int idLibro, int idUtente) {
        List<Libro> catalogo = getCatalogoCompleto();
        for (Libro l : catalogo) {
            if (l.getIdLibro() == idLibro) {
                if (LibroDAO.getInstance().controllaDisponibilita(idLibro)>0) {
                    int nuovaDisponibilita = LibroDAO.getInstance().controllaDisponibilita(idLibro) - 1; // Riduci la disponibilità di 1
                    LibroDAO.getInstance().aggiornaDisponibilita(idLibro, nuovaDisponibilita);
                    return PrestitoBusiness.getInstance().registraPrestito(idLibro, idUtente);
                }
                break; // Esci dal ciclo se trovi il libro
            }
        }
        return -1;
    }

    // 3. RESTITUIRE: Imposta la disponibilità a TRUE
    public int restituisciLibro(int idLibro) {
        List<Libro> catalogo = getCatalogoCompleto();
        for (Libro l : catalogo) {
            if (l.getIdLibro() == idLibro) {
                int nuovaDisponibilita = LibroDAO.getInstance().controllaDisponibilita(idLibro) + 1; // Aumenta la disponibilità di 1
                return LibroDAO.getInstance().aggiornaDisponibilita(idLibro, nuovaDisponibilita);
            }
        }
        return -1; // Se il libro non viene trovato, restituisci -1 o gestisci l'errore come preferisci
    }

    public int aggiornaDisponibilita(int idLibro, int nuovaDisponibilita) {
        return LibroDAO.getInstance().aggiornaDisponibilita(idLibro, nuovaDisponibilita);
    }

    public int inserisciLibro(Libro libro)
    {
        // Recuperiamo l'ID dell'autore appena inserito o esistente
        int id_autore = AutoreBusiness.getInstance().getAutoreByNome(libro.getAutore().getNome()).getIdAutore();
        libro.setIdLibro(id_autore); // Impostiamo l'ID dell'autore nel libro

        return LibroDAO.getInstance().InserisciLibro(libro);
    }

    public Libro getLibroByID(int idLibro) {
        List<Libro> catalogo = getCatalogoCompleto();
        for (Libro l : catalogo) {
            if (l.getIdLibro() == idLibro) {
                return l;
            }
        }
        return null; // Se il libro non viene trovato, restituisci null o gestisci l'errore come preferisci
    }

    public int getIdLibroByTitolo(String titolo) {
        List<Libro> catalogo = getCatalogoCompleto();
        for (Libro l : catalogo) {
            if (l.getTitolo().equalsIgnoreCase(titolo)) {
                return l.getIdLibro();
            }
        }
        return -1; // Se il libro non viene trovato, restituisci -1 o gestisci l'errore come preferisci
    }

    public Libro getLibroByTitolo(String titolo) {
        List<Libro> catalogo = getCatalogoCompleto();
        for (Libro l : catalogo) {
            if (l.getTitolo().equalsIgnoreCase(titolo)) {
                return l;
            }
        }
        return null; // Se il libro non viene trovato, restituisci null o gestisci l'errore come preferisci
    }
    public int eliminaLibro(int idLibro) {
        // Prima di eliminare il libro, controlla se è attualmente in prestito
        if (PrestitoBusiness.getInstance().getPrestitoByLibro(idLibro)==null) // Controlla se il libro è attualmente in prestito
        {
            PrestitoBusiness.getInstance().eliminaPrestitoByLibro(idLibro);
        }
        else
        {
            return -1; // Se il libro è in prestito, restituisci -1 o gestisci l'errore come preferisci
        }
        return LibroDAO.getInstance().eliminaLibro(idLibro);
    }

    public boolean verificaDisponibilita(int idLibro) {
        return LibroDAO.getInstance().controllaDisponibilita(idLibro) > 0; // Restituisce true se la disponibilità è maggiore di 0, altrimenti false
    }
}

