package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConfiguracaoDAO {

    public void insert(int idUsuario, int musica, int efeitoSonoro, boolean telaCheia) {
        String sql = "INSERT INTO configuracao (musica, efeito_sonoro, tela_cheia, usuario_id) VALUES (?,?,?,?)";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, musica);
            stmt.setInt(2, efeitoSonoro);
            stmt.setBoolean(3, telaCheia);
            stmt.setInt(4, idUsuario);
            stmt.executeUpdate();
            System.out.println("configurações inserido com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public void list() {
        String sql = "SELECT * FROM configuracao";

        try (Connection conn = Conexao.conectarBD();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idConfiguracao = rs.getInt("id_configuracao");
                    int musica = rs.getInt("musica");
                    int efeitoSonoro = rs.getInt("efeito_sonoro");
                    boolean telaCheia = rs.getBoolean("tela_cheia");
                    int idUsuario = rs.getInt("usuario_id");
                    System.out.println("ID configuração: " + idConfiguracao + ", música: " + musica + ", efeito sonoro: " + efeitoSonoro + ", tela cheia: " + telaCheia + ", ID usuário: " + idUsuario);        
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

    public void updateMusic(int idUsuario, int musica) {
        String sql = "UPDATE configuracao c " +
                     "INNER JOIN usuario u ON c.usuario_id = u.id_usuario " +
                     "SET c.musica = ? " +
                     "WHERE u.id_usuario = ?";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, musica);
            stmt.setInt(2, idUsuario);
            stmt.executeUpdate();
            System.out.println("Registro atualizado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    public void updateSFX(int idUsuario, int efeitoSonoro) {
        String sql = "UPDATE configuracao c " +
                     "INNER JOIN usuario u ON c.usuario_id = u.id_usuario " +
                     "SET c.efeito_sonoro = ? " +
                     "WHERE u.id_usuario = ?";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, efeitoSonoro);
            stmt.setInt(2, idUsuario);
            stmt.executeUpdate();
            System.out.println("Registro atualizado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    public void updateFullScreen(int idUsuario, boolean telaCheia) {
        String sql = "UPDATE configuracao c " +
                     "INNER JOIN usuario u ON c.usuario_id = u.id_usuario " +
                     "SET c.tela_cheia = ? " +
                     "WHERE u.id_usuario = ?";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setBoolean(1, telaCheia);
            stmt.setInt(2, idUsuario);
            stmt.executeUpdate();
            System.out.println("Registro atualizado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    public int getMusic(int idUsuario) { 
        int getMusic = 0;
        String sql = "SELECT musica FROM configuracao WHERE usuario_id = ?";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {
            
            stmt.setInt(1, idUsuario);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    getMusic = rs.getInt("musica");

                    System.out.println("Música: " + getMusic);
                } else {
                    System.out.println("Nenhuma configuração encontrada para o usuário ID: " + idUsuario);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return getMusic;
    }

    public int getSFX(int idUsuario) {
        int getSFX = 0;
        String sql = "SELECT efeito_sonoro FROM configuracao WHERE usuario_id = ?";

        try (Connection conexao = Conexao.conectarBD();
            PreparedStatement stmt = conexao.prepareStatement(sql)) {
            
            stmt.setInt(1, idUsuario);

            try (ResultSet rs = stmt.executeQuery()) {
                
                if (rs.next()) {
                    getSFX = rs.getInt("efeito_sonoro");

                    System.out.println("Efeito Sonoro: " + getSFX);
                } else {
                    System.out.println("Nenhuma configuração encontrada para o usuário ID: " + idUsuario);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao pegar valor: " + e.getMessage());
        }
        return getSFX;
    }
}
