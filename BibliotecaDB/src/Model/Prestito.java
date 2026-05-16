package Model;

import java.time.LocalDate;

public class Prestito
{
    private int idPrestito;
    private int idUtente;
    private int idLibro;


    public Prestito(int idLibro , int idUtente){
        this.idUtente = idUtente;
        this.idLibro = idLibro;
    }

    // Getter
    public int getIdPrestito() { return idPrestito; }
    public int getIdUtente() { return idUtente; }
    public int getIdLibro() { return idLibro; }

    // Setter
    public void setIdPrestito(int idPrestito) { this.idPrestito = idPrestito; }
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }

}
