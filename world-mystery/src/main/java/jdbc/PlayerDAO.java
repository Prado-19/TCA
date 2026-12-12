package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerDAO {

    public void insert(String nome) {
        String sql = "INSERT INTO player (nome) VALUES (?)";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.executeUpdate();
            System.out.println("Player inserido com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public String getNome() {
        String nome = "";
        String sql = "SELECT nome FROM player WHERE id_player = 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    nome = rs.getString("nome");

                    System.out.println("Nome: " + nome);
                } else {
                    System.out.println("Nenhum nome encontrada para o usuário ID: ");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return nome;
    }

    public void list() {
        String sql = "SELECT * FROM player";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idPlayer = rs.getInt("id_player");
                    int posicaoX = rs.getInt("posicao_x");
                    int posicaoY = rs.getInt("posicao_y");
                    String direcaoPlayer = rs.getString("direcao_player");
                    int moedas = rs.getInt("moedas");
                    System.out.println("ID: " + idPlayer + ", posição X: " + posicaoX + ", posição Y: " + posicaoY + ", direcao: " + direcaoPlayer + ", moedas: " + moedas);        
                }
        } catch (SQLException e) {
            System.err.println("Erro ao listar player: " + e.getMessage());
        }
    }

    public void delete() {
        String sql = "DELETE FROM player WHERE id_player = 1";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.executeUpdate();
            System.out.println("Player deletado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao deletar: " + e.getMessage());
        }
    }

    public void update(int posicaoX, int posicaoY, String direcaoPlayer, int moedas) {
        String sql = "UPDATE player SET posicao_X = ?, posicao_Y = ?, direcao_player = ?, moedas = ? WHERE id_player = 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, posicaoX);
            stmt.setInt(2, posicaoY);
            stmt.setString(3, direcaoPlayer);
            stmt.setInt(4, moedas);
            stmt.executeUpdate();
            System.out.println("Registro atualizado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    public boolean registroJaExiste() {
        String sql = "SELECT 1 FROM player LIMIT 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return false;
    }

    public int getPosicaoX() { 
        int posicaoX = 0;
        String sql = "SELECT posicao_x FROM player WHERE id_player = 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    posicaoX = rs.getInt("posicao_x");

                    System.out.println("Posucao X: " + posicaoX);
                } else {
                    System.out.println("Nenhuma configuração encontrada para o usuário ID: ");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return posicaoX;
    }

    public int getPosicaoY() { 
        int posicaoY = 0;
        String sql = "SELECT posicao_y FROM player WHERE id_player = 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    posicaoY = rs.getInt("posicao_y");

                    System.out.println("Posicao Y: " + posicaoY);
                } else {
                    System.out.println("Nenhuma configuração encontrada para o usuário ID: ");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return posicaoY;
    }

    public String getDirecaoPlayer() { 
        String direcaoPlayer = "";
        String sql = "SELECT direcao_player FROM player WHERE id_player = 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    direcaoPlayer = rs.getString("direcao_player");

                    System.out.println("Direcao: " + direcaoPlayer);
                } else {
                    System.out.println("Nenhuma configuração encontrada para o usuário ID: ");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return direcaoPlayer;
    }

    public int getMoedas() { 
        int moedas = 0;
        String sql = "SELECT moedas FROM player WHERE id_player = 1";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    moedas = rs.getInt("moedas");

                    System.out.println("Moedas: " + moedas);
                } else {
                    System.out.println("Nenhuma configuração encontrada para o usuário ID: ");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return moedas;
    }
}
