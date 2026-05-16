package DAO;
import java.sql.*;

import Database.DatabaseManager;
import Model.Autore;

public class AutoreDAO
{
        private static AutoreDAO instance;

        public static AutoreDAO getInstance()
        {
            if (instance == null)
                instance = new AutoreDAO();
            return instance;
        }

        private AutoreDAO()
        {}

    public Autore getAutoreById(int id) {
        String sql = "SELECT * FROM Autore WHERE id_autore = " + id;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Autore(rs.getInt("id_autore"), rs.getString("nome"), rs.getString("biografia"));
            }
        } catch (SQLException e)
        { System.err.println("Errore recupero autori: " + e.getMessage()); }
        return null;
    }

    public Autore getAutoreByNome(String nome) {
        String sql = "SELECT * FROM Autore WHERE nome = '" + nome + "'";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Autore(rs.getInt("id_autore"), rs.getString("nome"), rs.getString("biografia"));
            }
        } catch (SQLException e)
        { System.err.println("Errore recupero autori: " + e.getMessage()); }
        return null;
    }

    public int eliminaAutore(int id) {
        String sql = "DELETE FROM Autore WHERE id_autore = " + id;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Errore eliminazione autore: " + e.getMessage());
            return 0;
        }
    }

    public int inserisciAutore(Autore autore) {
        // 1. Usa i punti di domanda '?', non concatenare con +
        String sql = "INSERT INTO autore (nome, biografia) VALUES (?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {
            // 2. pstmt.setString gestisce in automatico gli apostrofi!
            pstmt.setString(1, autore.getNome());
            pstmt.setString(2, autore.getBiografia());

            // 3. executeUpdate() restituisce il numero di righe colpite
            int righeColpite = pstmt.executeUpdate();

            if (righeColpite > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) // Ottieni le chiavi generate (ID auto-increment)
                {
                    if (rs.next()) // Se c'è un ID generato, restituiscilo
                    {
                        return rs.getInt(1);
                    }
                }
                return 1; // Se non è auto-increment, ritorna comunque successo
            }
            return 0;

        } catch (SQLException e) {
            System.err.println("ERRORE SQL: " + e.getErrorCode() + " - " + e.getMessage());
            return 0;
        }
    }
}
