package Model;

public class Autore
{
    int idAutore;
    private String nome;
    private String biografia;

    public Autore(int idAutore, String nome, String biografia) {
        this.idAutore = idAutore;
        this.nome = nome;
        this.biografia = biografia;
    }

    public Autore(String nome, String biografia) {
        this.nome = nome;
        this.biografia = biografia;
    }

    public int getIdAutore() {
        return idAutore;
    }

    public String getNome() {
        return nome;
    }

    public String getBiografia() {
        return biografia;
    }


    public void setIdAutore(int idAutore) {
        this.idAutore = idAutore;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setBiografia(String biografia) {}

}
