package Model;

public class Utente
{
    private int idUtente;
    private String username;
    private String nome;
    private String password;
    private String ruolo;

    public Utente(int idUtente, String username, String nome, String password, String email) {
        this.idUtente = idUtente;
        this.username = username;
        this.nome = nome;
        this.password = password;
        this.ruolo = email;
    }

    // Getter (serviranno per sapere chi sta prendendo il libro)
    public int getIdUtente() { return idUtente; }
    public String getUsername() { return username; }
    public String getNome() { return nome; }
    public String getPassword() { return password; }
    public String getRuolo() { return ruolo; }

    // Setter (serviranno per sapere chi sta prendendo il libro)
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }
    public void setUsername(String username) { this.username = username; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPassword(String password) { this.password = password; }
    public void setRuolo(String ruolo) { this.ruolo = ruolo; }

}
