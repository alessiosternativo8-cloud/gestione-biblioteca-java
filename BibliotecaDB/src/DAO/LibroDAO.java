//si occupa della connesione al database e di eseguire le query SQL, restituendo i risultati alla classe che le ha chiamate (in questo caso, LibroDAO).
package DAO;
import Database.DatabaseManager;
import Model.Autore;
import Model.Libro;

import java.sql.*; // Importa gli strumenti per parlare con il database
import java.util.ArrayList; // Serve per creare la lista di libri
import java.util.List;

public class LibroDAO
{
    // 1. L'unica istanza permessa
    //Singleton: pattern che permette di avere una sola istanza di una classe, e fornisce un punto di accesso globale a quell'istanza.
    private static LibroDAO instance;


    // 2. Costruttore privato (nessuno può fare 'new LibroDAO()')
    private LibroDAO() {}

    // 3. Metodo per ottenere l'istanza
    public static LibroDAO getInstance() {
        if (instance == null) {
            instance = new LibroDAO();
        }
        return instance;
    }
    // Questo metodo restituisce una lista di oggetti "Libro"
    public List<Libro> prendiTuttiILibri() {
        // 1. Creiamo una lista vuota dove metteremo i libri che troviamo
        List<Libro> listaLibri = new ArrayList<>();

        // 2. Scriviamo la query SQL che ci serve per prendere i dati dei libri dal database
        // Usiamo una JOIN per prendere anche il nome dell'autore invece del solo ID
        String sql = "SELECT l.id_libro, l.titolo, l.disponibile, l.trama, a.id_autore, a.biografia, a.nome AS nome_autore " +
                "FROM libro l JOIN Autore a ON l.id_autore = a.id_autore";

        // 3. Apriamo la connessione (il "tubo") verso il database
        try (Connection conn = DatabaseManager.getConnection(); //connessione al database
             PreparedStatement stmt = conn.prepareStatement(sql); //mando la domanda al database
             ResultSet rs = stmt.executeQuery()) // ricevo la risposta dal database
        {
            // 4. Il ResultSet (rs) è come una tabella virtuale.
            // Con il ciclo "while" la leggiamo riga dopo riga.
            while (rs.next()) {

                // --- TRADUZIONE RIGA PER RIGA ---

                // Leggiamo i dati dalla colonna del database
                int id = rs.getInt("id_libro");
                String titolo = rs.getString("titolo");
                String nomeAutore = rs.getString("nome_autore");
                String biografia = rs.getString("biografia");
                int id_autore = rs.getInt("id_autore");
                int dispInt = rs.getInt("disponibile");
                String trama = rs.getString("trama");

                // Fondamentale: leggiamo se il libro è disponibile (0 o 1 nel DB)
                // rs.getBoolean trasforma automaticamente 1 in true e 0 in false

                Autore autore = new Autore(id_autore, nomeAutore, biografia );
                // Creiamo l'oggetto Java "Libro" con questi dati
                Libro libroTrovato = new Libro(id, titolo, autore, dispInt, trama);

                // Aggiungiamo il libro alla nostra lista
                listaLibri.add(libroTrovato);
            }

        } catch (SQLException e) {
            // Se qualcosa va storto (es. database spento o errore SQL), lo scriviamo qui
            System.out.println("Errore nel recupero dei libri: " + e.getMessage());
        }

        // 5. Restituiamo la lista completa alla nostra interfaccia
        return listaLibri;
    }

    public int aggiornaDisponibilita(int idLibro, int disponibile) {
        String sql = "UPDATE libro SET disponibile = "+disponibile+" WHERE id_libro = "+idLibro;

        int rowsAffected = 0; // Variabile per tenere traccia del numero di righe aggiornate
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Eseguiamo l'aggiornamento
            rowsAffected = stmt.executeUpdate(); // Restituisce il numero di righe aggiornate

        } catch (SQLException e) {
            System.out.println("Errore nell'aggiornamento della disponibilità: " + e.getMessage());
        }
        return rowsAffected; // Se è 1, l'aggiornamento è riuscito; se è 0, non è stato trovato il libro

    }

    // Questo metodo restituisce 1 se il libro è disponibile, 0 se non lo è o se c'è un errore

    public int controllaDisponibilita(int idLibro) {
        // 1. Usa il '?' per il parametro
        String sql = "SELECT disponibile FROM libro WHERE id_libro = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // 2. Imposta il valore in modo sicuro
            stmt.setInt(1, idLibro);

            try (ResultSet rs = stmt.executeQuery()) {
                // 3. Spostati sulla prima riga restituita dal DB!
                if (rs.next()) {
                    return rs.getInt("disponibile"); // Ritorna il numero di copie (es. 5)
                }
            }

        } catch (SQLException e) {
            System.out.println("Errore nel controllo della disponibilità: " + e.getMessage());
        }
        return 0; // Se il libro non esiste o c'è un errore, restituisce 0 copie
    }

    public int InserisciLibro(Libro libro) {
        // 1. Usa i segnaposti '?'
        String sql = "INSERT INTO libro (titolo, id_autore, disponibile, trama) VALUES (?, ?, ?, ?)";

        int rowsAffected = 0;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // 2. "Riempi" i segnaposti con i dati dell'oggetto libro
            stmt.setString(1, libro.getTitolo());
            stmt.setInt(2, libro.getAutore().getIdAutore());
            stmt.setInt(3, libro.isDisponibile());
            stmt.setString(4, libro.getTrama());

            // Ora la query è sicura e corretta!
            rowsAffected = stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Errore nell'inserimento del libro: " + e.getMessage());
        }
        return rowsAffected;
    }

    public Libro getLibroByTitolo(String titolo) {
        String sql = "SELECT l.id_libro, l.titolo, l.disponibile, l.trama, a.id_autore, a.biografia a.nome AS nome_autore " +
                "FROM libro l JOIN Autore a ON l.id_autore = a.id_autore WHERE l.titolo = '"+titolo+"'";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int id = rs.getInt("id_libro");
                String nomeAutore = rs.getString("nome_autore");
                String biografia = rs.getString("biografia");
                int id_autore = rs.getInt("id_autore");
                int dispInt = rs.getInt("disponibile");
                String trama = rs.getString("trama");

                Autore autore = new Autore(id_autore, nomeAutore, biografia);
                return new Libro(id, titolo, autore, dispInt, trama);
            }

        } catch (SQLException e) {
            System.out.println("Errore nel recupero del libro per titolo: " + e.getMessage());
        }
        return null; // Se non troviamo il libro, restituiamo null
    }


    public int eliminaLibro(int idLibro) {
        String sql = "DELETE FROM libro WHERE id_libro = "+idLibro;

        int rowsAffected = 0;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            rowsAffected = stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Errore nell'eliminazione del libro: " + e.getMessage());
        }
        return rowsAffected; // Se è 1, l'eliminazione è riuscita; se è 0, non è stato trovato il libro
    }


}
