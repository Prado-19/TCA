package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemDAO {

    public void insert(String nomeItem, String tipo) {
        String sql = "INSERT INTO item (nome_item, tipo) VALUES (?,?)";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeItem);
            stmt.setString(2, tipo);
            stmt.executeUpdate();
            System.out.println("item inserido com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public void list() {
        String sql = "SELECT * FROM item";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idItem = rs.getInt("id_item");
                    String nomeItem = rs.getString("nome_item");
                    String tipo = rs.getString("tipo");
                    System.out.println("ID: " + idItem + ", nome item: " + nomeItem + ", tipo: " + tipo);        
                }
        } catch (SQLException e) {
            System.err.println("Erro ao listar configurações: " + e.getMessage());
        }
    }

    public void delete(int idConfiguracao) {
        String sql = "DELETE FROM configuraçao WHERE id_configuracao = ?";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idConfiguracao);
            stmt.executeUpdate();
            System.out.println("Configurações deletado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao deletar: " + e.getMessage());
        }
    }
}
