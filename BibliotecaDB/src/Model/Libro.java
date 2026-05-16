package Model;

public class Libro
{
    private int idLibro;
    private String titolo;
    private Autore autore; // Per semplicità lo mettiamo come String qui
    private int disponibile;
    private String trama;

    public Libro(int idLibro, String titolo, Autore autore, int disponibile, String trama) {
        this.idLibro = idLibro;
        this.titolo = titolo;
        this.autore = autore;
        this.disponibile = disponibile;
        this.trama = trama;
    }

    public Libro(String titolo, Autore autore, int disponibile, String trama) {
        this.titolo = titolo;
        this.autore = autore;
        this.disponibile = disponibile;
        this.trama = trama;
    }

    // Getter
    public int getIdLibro() { return idLibro; }
    public String getTitolo() { return titolo; }
    public Autore getAutore() { return autore; }
    public int isDisponibile() { return disponibile; }
    public String getTrama() { return trama; }

    // Setter
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
    public void setTitolo(String titolo) { this.titolo = titolo; }
    public void setAutore(Autore autore) { this.autore = autore; }
    public void setIdAutore(int idAutore) { this.autore.setIdAutore(idAutore); }
    public void setDisponibile(int disponibile) { this.disponibile = disponibile; }
    public void setTrama(String trama) { this.trama = trama; }

}
