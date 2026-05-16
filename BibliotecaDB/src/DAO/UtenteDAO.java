package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Database.DatabaseManager;
import Model.Utente;

public class UtenteDAO
{
    private static UtenteDAO instance;

    public static UtenteDAO getInstance()
    {
        if (instance == null) {
            instance = new UtenteDAO();
        }
        return instance;
    }

    private UtenteDAO() {}

    // 1. Recupera un utente tramite il suo ID
    public Utente getUtenteById(int id) {
        String sql = "SELECT * FROM utente WHERE id_utente = " + id;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Utente(
                        rs.getInt("id_utente"),
                        rs.getString("username"),
                        rs.getString("nome"),
                        rs.getString("password"),
                        rs.getString("ruolo")
                );
            }
        } catch (SQLException e) {
            System.err.println("Errore recupero utente per ID: " + e.getMessage());
        }
        return null;
    }

    // 2. Recupera un utente tramite il suo Username (utile per il login)
    public Utente getUtenteByUsername(String username) {
        String sql = "SELECT * FROM utente WHERE username = '" + username + "'";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Utente(
                        rs.getInt("id_utente"),
                        rs.getString("username"),
                        rs.getString("nome"),
                        rs.getString("password"),
                        rs.getString("ruolo")
                );
            }
        } catch (SQLException e) {
            System.err.println("Errore recupero utente per username: " + e.getMessage());
        }
        return null;
    }

    public Utente getUtenteByPassword(String password) {
        String sql = "SELECT * FROM utente WHERE password = '" + password + "'";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Utente(
                        rs.getInt("id_utente"),
                        rs.getString("username"),
                        rs.getString("nome"),
                        rs.getString("password"),
                        rs.getString("ruolo")
                );
            }
        } catch (SQLException e) {
            System.err.println("Errore recupero utente per password: " + e.getMessage());
        }
        return null;
    }

    // 3. Inserisce un nuovo utente nel database
    public boolean inserisciUtente(String username, String nome, String password, String ruolo) {
        String sql = "INSERT INTO utente (username, nome, password, ruolo) VALUES ('" + username + "', '" + nome + "', '" + password + "', '" + ruolo + "')";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            int righeInserite = pstmt.executeUpdate();
            return righeInserite > 0;
        } catch (SQLException e) {
            System.err.println("Errore inserimento utente: " + e.getMessage());
        }
        return false;
    }

    // 4. Recupera tutti gli utenti filtrati per ruolo (es. tutti i "clienti" o tutti gli "amministratori")
    public List<Utente> getUtentiByRuolo(String ruolo) {
        List<Utente> listaUtenti = new ArrayList<>();
        String sql = "SELECT * FROM utente WHERE ruolo = '" + ruolo + "'";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                listaUtenti.add(new Utente(
                        rs.getInt("id_utente"),
                        rs.getString("username"),
                        rs.getString("nome"),
                        rs.getString("password"),
                        rs.getString("ruolo")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Errore recupero utenti per ruolo: " + e.getMessage());
        }
        return listaUtenti;
    }

    // 5. Elimina un utente dal database tramite ID
    public boolean eliminaUtente(int id) {
        String sql = "DELETE FROM utente WHERE id_utente = " + id;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            int righeCancellate = pstmt.executeUpdate();
            return righeCancellate > 0;
        } catch (SQLException e) {
            System.err.println("Errore eliminazione utente: " + e.getMessage());
        }
        return false;
    }

}
