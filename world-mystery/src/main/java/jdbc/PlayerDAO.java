package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerDAO {

    public void insert(int nivel_player, int experiencia) {
        String sql = "INSERT INTO player (nivel_player, experiencia) VALUES (?,?)";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, nivel_player);
            stmt.setInt(2, experiencia);
            stmt.executeUpdate();
            System.out.println("Player inserido com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public void list() {
        String sql = "SELECT * FROM player";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idPlayer = rs.getInt("id_player");
                    int nivelPlayer = rs.getInt("nivel_player");
                    int experiencia = rs.getInt("experiencia");
                    System.out.println("ID: " + idPlayer + ", nivel player: " + nivelPlayer + ", experiencia: " + experiencia);        
                }
        } catch (SQLException e) {
            System.err.println("Erro ao listar player: " + e.getMessage());
        }
    }

    public void delete(int idPlayer) {
        String sql = "DELETE FROM player WHERE id_player = ?";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPlayer); 
            stmt.executeUpdate();
            System.out.println("Player deletado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao deletar: " + e.getMessage());
        }
    }
}
