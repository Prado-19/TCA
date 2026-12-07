package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InventarioDAO {

    public void insert(int quantidade) {
        String sql = "INSERT INTO inventario (quantidade) VALUES (?)";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quantidade);
            stmt.executeUpdate();
            System.out.println("inventario inserido com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public void list() {
        String sql = "SELECT * FROM inventario";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int id_inventario = rs.getInt("id_inventario");
                    int quantidade = rs.getInt("quantidade");
                    System.out.println("ID: " + id_inventario + ", quantidade: " + quantidade);        
                }
        } catch (SQLException e) {
            System.err.println("Erro ao listar player: " + e.getMessage());
        }
    }

    public void delete(int id_player) {
        String sql = "DELETE FROM player WHERE id_player = ?";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_player); 
            stmt.executeUpdate();
            System.out.println("Player deletado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao deletar: " + e.getMessage());
        }
    }
}
