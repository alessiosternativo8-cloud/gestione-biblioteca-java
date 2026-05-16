package Model;

public class LoginResponse
{
    public enum LoginResult {LOGIN_OK, WRONG_PASSWORD, USER_NOT_EXISTS}
    //insieme di costanti che rappresentano i possibili risultati del login

    String message;
    Utente utente;// se il login è ok, contiene l'utente loggato, altrimenti è nul.
    LoginResult result;


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Utente getUtente() {
        return utente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }



    public LoginResult getResult() {
        return result;
    }

    public void setResult(LoginResult result) {
        this.result = result;
    }
}
