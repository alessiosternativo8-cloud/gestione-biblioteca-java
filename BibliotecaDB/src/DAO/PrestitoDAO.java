package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Database.DatabaseManager;
import Model.Prestito;

public class PrestitoDAO
{
    private static PrestitoDAO instance;

    public static PrestitoDAO getInstance()
    {
        if (instance == null) {
            instance = new PrestitoDAO();
        }
        return instance;
    }

    private PrestitoDAO() {}

    // 1. Recupera un prestito specifico tramite il suo ID
    public Prestito getPrestitoById(int id) {
        String sql = "SELECT * FROM prestito WHERE id_prestito = "+ id;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            Prestito prestito = null;
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                            int id_prestito= rs.getInt("id_prestito");
                            int id_libro = rs.getInt("id_libro");
                            int id_utente = rs.getInt("id_utente");
                            prestito = new Prestito(id_libro, id_utente);
                            prestito.setIdPrestito(id_prestito);
                            return prestito;
                }
            }
        } catch (SQLException e) {
            System.err.println("Errore recupero prestito per ID: " + e.getMessage());
        }
        return null;// Se non viene trovato un prestito con l'ID specificato
    }

    public Prestito getPrestitoByLibro(int idLibro) {
        String sql = "SELECT * FROM prestito WHERE id_libro = "+ idLibro;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            Prestito prestito = null;
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                            int id_prestito= rs.getInt("id_prestito");
                            int id_libro = rs.getInt("id_libro");
                            int id_utente = rs.getInt("id_utente");
                            prestito = new Prestito(id_libro, id_utente);
                            prestito.setIdPrestito(id_prestito);
                            return prestito;
                }
            }
        } catch (SQLException e) {
            System.err.println("Errore recupero prestito per ID libro: " + e.getMessage());
        }
        return null;// Se non viene trovato un prestito con l'ID libro specificato
    }

    // 2. Recupera tutti i prestiti (ID libro e ID prestito) associati a un utente
    public List<Prestito> getPrestitiByUtente(int idUtente) {
        List<Prestito> listaPrestiti = new ArrayList<>();
        String sql = "SELECT * FROM prestito WHERE id_utente = "+ idUtente;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id_prestito= rs.getInt("id_prestito");
                    int id_libro = rs.getInt("id_libro");
                    int id_utente = rs.getInt("id_utente");
                    Prestito prestito = new Prestito(id_libro, id_utente);
                    prestito.setIdPrestito(id_prestito);

                    listaPrestiti.add(prestito);
                }
            }
        } catch (SQLException e) {
            System.err.println("Errore recupero prestiti utente: " + e.getMessage());
        }
        return listaPrestiti;
    }

    // 3. Registra un nuovo prestito collegando ID libro e ID utente
    public boolean registraPrestito(int idLibro, int idUtente) {
        String sql = "INSERT INTO prestito (id_libro, id_utente) VALUES ("+idLibro+","+idUtente+")";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int righeInserite = pstmt.executeUpdate();
            return righeInserite > 0;

        } catch (SQLException e) {
            System.err.println("Errore registrazione prestito: " + e.getMessage());
        }
        return false;
    }

    // 4. Elimina un prestito (es. quando il libro viene restituito e si cancella il record)
    public boolean eliminaPrestito(int idPrestito) {
        String sql = "DELETE FROM prestito WHERE id_prestito = "+ idPrestito;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int righeCancellate = pstmt.executeUpdate();
            return righeCancellate > 0;

        } catch (SQLException e) {
            System.err.println("Errore eliminazione prestito: " + e.getMessage());
        }
        return false;
    }

    public int eliminaPrestitoByUtente(int idUtente) {
        String sql = "DELETE FROM prestito WHERE id_utente = "+ idUtente;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int righeCancellate = pstmt.executeUpdate();
            return righeCancellate;

        } catch (SQLException e) {
            System.err.println("Errore eliminazione prestiti utente: " + e.getMessage());
        }
        return 0;
    }

     public int eliminaPrestitoByLibro(int idLibro) {
        String sql = "DELETE FROM prestito WHERE id_libro = "+ idLibro;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int righeCancellate = pstmt.executeUpdate();
            return righeCancellate;

        } catch (SQLException e) {
            System.err.println("Errore eliminazione prestiti libro: " + e.getMessage());
        }
        return 0;
    }


    // 5. Recupera i prestiti attivi (non restituiti) di un utente, includendo il titolo del libro
    public List<Object[]> getPrestitiAttiviPerUtente(int idUtente) {
        List<Object[]> lista = new ArrayList<>();
        // Modifica i nomi di colonne e tabelle in base al tuo database concreto
        String sql = "SELECT p.id_prestito, l.titolo FROM prestito p JOIN libro l ON p.id_libro = l.id_libro WHERE p.id_utente = ?"; // o p.stato = 'ATTIVO'

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idUtente);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                lista.add(new Object[]{
                        rs.getInt("id_prestito"),
                        rs.getString("titolo"),
                });
            }
        } catch (SQLException e) {
            System.err.println("Errore nel recupero dei prestiti utente: " + e.getMessage());
        }
        return lista;
    }
}
