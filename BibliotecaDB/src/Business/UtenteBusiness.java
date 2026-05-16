package Business;

import java.util.List;
import DAO.UtenteDAO;
import Model.LoginResponse;
import Model.Utente;

public class UtenteBusiness
{
    private static UtenteBusiness instance;

    public static synchronized UtenteBusiness getInstance()
    {
        if (instance == null) {
            instance = new UtenteBusiness();
        }
        return instance;
    }

    private UtenteBusiness() {}

    // 1. Recupera un utente tramite il suo ID
    public Utente getUtenteById(int id) {
        return UtenteDAO.getInstance().getUtenteById(id);
    }

    // 2. Recupera un utente tramite il suo Username (utile per la fase di Login)
    public Utente getUtenteByUsername(String username) {
        return UtenteDAO.getInstance().getUtenteByUsername(username);
    }

    public Utente getUtenteByPassword(String password) {
        return UtenteDAO.getInstance().getUtenteByPassword(password);
    }

    // 3. Inserisce un nuovo utente nel database
    public boolean inserisciUtente(String username, String nome, String password, String ruolo) {
        return UtenteDAO.getInstance().inserisciUtente(username, nome, password, ruolo);
    }

    // 4. Recupera tutti gli utenti filtrati per ruolo (es. "cliente" o "amministratore")
    public List<Utente> getUtentiByRuolo(String ruolo) {
        return UtenteDAO.getInstance().getUtentiByRuolo(ruolo);
    }

    // 5. Elimina un utente dal database tramite ID
    public boolean eliminaUtente(int id) {
        PrestitoBusiness.getInstance().eliminaPrestitoByUtente(id);
        return UtenteDAO.getInstance().eliminaUtente(id);
    }


    public LoginResponse login (String username, String password) //deve restituire i dettagli dell'esito del Login
    {
        LoginResponse res = new LoginResponse();
        res.setMessage("Errore non definito."); //messaggio di default
        Utente u = getUtenteByUsername(username);

        // esiti:
        // 1 username non esistente
        if(u == null)
        {
            res.setMessage("L'utente indicato non esiste");
            res.setResult(LoginResponse.LoginResult.USER_NOT_EXISTS);
            return res; //esce subito da questo metodo, non va avanti
        }

        // 2 username corretto, ma la passord è sbagliata
        if (u != null)
        {   //se la password è errata
            if (u.getPassword().equals(password) == false)
            {
                res.setMessage("La password è errata");
                res.setResult(LoginResponse.LoginResult.WRONG_PASSWORD);
                return res;
            }
        }

        // 3 ottenere i dati dell'utente se è tutto corretto
        //utente abilitato
        res.setMessage("Benvenuto " + u.getNome() + "!");
        res.setUtente(u);
        res.setResult(LoginResponse.LoginResult.LOGIN_OK);
        return res;
    }

}