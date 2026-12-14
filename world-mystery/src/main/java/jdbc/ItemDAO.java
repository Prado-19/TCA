package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ItemDAO {

    public void insert(String nomeItem, int tipo, int preco) {
        String sql = "INSERT INTO item (nome_item, tipo, preco) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, nomeItem);
            stmt.setInt(2, tipo);
            stmt.setInt(3, preco);
            stmt.executeUpdate();
            System.out.println("item inserido com sucesso!");

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    int idGerado = keys.getInt(1);
                    System.out.println("ID criado: " + idGerado);
                }
            }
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
                    int tipo = rs.getInt("tipo");
                    int preco = rs.getInt("preco");
                    System.out.println("ID: " + idItem + ", nome item: " + nomeItem + ", tipo: " + tipo + ", preco: " + preco);        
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

    public boolean registroJaExiste() {
        String sql = "SELECT 1 FROM item LIMIT 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return false;
    }

    public void update(String name, int type, int price) {
        String sql = "UPDATE item SET nome_item = ?, tipo = ?, preco = ? WHERE id_player = 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            // stmt.setInt(1, posicaoX);
            // stmt.setInt(2, posicaoY);
            // stmt.setString(3, direcaoPlayer);
            // stmt.setInt(4, moedas);
            stmt.executeUpdate();
            System.out.println("Registro atualizado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }
}
