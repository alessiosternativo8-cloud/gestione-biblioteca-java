package Business;

import DAO.PrestitoDAO;
import Model.Prestito;

import java.util.List;

public class PrestitoBusiness {
    private static PrestitoBusiness instance;

    public static synchronized PrestitoBusiness getInstance()
    {
        if (instance == null)
            instance = new PrestitoBusiness();
        return instance;
    }

    private PrestitoBusiness(){}

    public Prestito getPrestitoById(int idPrestito)
    {
        return PrestitoDAO.getInstance().getPrestitoById(idPrestito);
    }

    public Prestito getPrestitoByLibro(int idLibro)
    {
        return PrestitoDAO.getInstance().getPrestitoByLibro(idLibro);
    }

    public int eliminaPrestitoByUtente(int idUtente)
    {
        return PrestitoDAO.getInstance().eliminaPrestitoByUtente(idUtente);
    }

     public int eliminaPrestitoByLibro(int idLibro)
    {
        return PrestitoDAO.getInstance().eliminaPrestitoByLibro(idLibro);
    }

    public List<Prestito> getPrestitiByUtente(int idUtente)
    {
        return PrestitoDAO.getInstance().getPrestitiByUtente(idUtente);
    }

    public List<Object[]> getPrestitiAttiviPerUtente(int idUtente)
    {
        return PrestitoDAO.getInstance().getPrestitiAttiviPerUtente(idUtente);
    }

    public int controlloLibroInPrestito(int idLibro, int idUtente)
    {
        List<Prestito> prestitiAttivi = PrestitoDAO.getInstance().getPrestitiByUtente(idUtente);// Ottieni i prestiti attivi dell'utente
        for (Prestito prestito : prestitiAttivi) {
            if (prestito.getIdLibro() == idLibro) {
                return 1; // Il libro è già in prestito all'utente
            }
        }
        return 0; // Il libro non è in prestito all'utente

    }

    public int registraPrestito(int idLibro, int idUtente)
    {
        PrestitoDAO.getInstance().registraPrestito(idLibro, idUtente);
        return 0;
    }

}
