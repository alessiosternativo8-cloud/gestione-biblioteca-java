package Business;

import DAO.AutoreDAO;
import Model.Autore;

public class AutoreBusiness {

    private static AutoreBusiness instance;

    public static synchronized AutoreBusiness getInstance()
    {
        if (instance == null)
            instance = new AutoreBusiness();
        return instance;
    }

    private AutoreBusiness(){}


    public Autore getAutoreById(int idAutore)
    {
        return AutoreDAO.getInstance().getAutoreById(idAutore);
    }

    public int aggiungiAutore(String nome, String biografia)
    {
        Autore autore = new Autore(nome, biografia);
        return AutoreDAO.getInstance().inserisciAutore(autore);
    }

    public Autore getAutoreByNome(String nome)
    {
        return AutoreDAO.getInstance().getAutoreByNome(nome);
    }

    public int eliminaAutore(int idAutore)
    {
        return AutoreDAO.getInstance().eliminaAutore(idAutore);
    }


}
