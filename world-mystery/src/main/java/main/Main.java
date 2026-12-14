package main;
import java.util.Scanner;

import javax.swing.JFrame;

import jdbc.ConfiguracaoDAO;
import jdbc.PlayerDAO;

public class Main {

    public static JFrame window; 
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fecha completamente a janela
        window.setResizable(false); // janela não redimencionável
        window.setTitle("WORLD MYSTERY"); // define o título da janela

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        
        PlayerDAO playerDAO = new PlayerDAO();
        if (playerDAO.registroJaExiste() == false) {
            System.out.println("Digite o nome: ");
            gamePanel.player.name = scanner.nextLine();
            playerDAO.insert(gamePanel.player.name);
            gamePanel.player.name = playerDAO.getNome();
            gamePanel.player.worldX = playerDAO.getPosicaoX() * gamePanel.tileSize;
            gamePanel.player.worldY = playerDAO.getPosicaoY() * gamePanel.tileSize;
            gamePanel.player.direction = playerDAO.getDirecaoPlayer();
            gamePanel.player.coin = playerDAO.getMoedas();
            playerDAO.list();
        } else {
            gamePanel.player.name = playerDAO.getNome();
            playerDAO.list();
        }

        ConfiguracaoDAO configuracaoDAO = new ConfiguracaoDAO();
        if (configuracaoDAO.registroJaExiste() == false) {
            configuracaoDAO.insert();
            gamePanel.music.volumeScale = configuracaoDAO.getMusic();
            gamePanel.se.volumeScale = configuracaoDAO.getSFX();
            configuracaoDAO.list();
        } else {
            gamePanel.music.volumeScale = configuracaoDAO.getMusic();
            gamePanel.se.volumeScale = configuracaoDAO.getSFX();
            configuracaoDAO.list();
        }

        window.pack(); // redimenciona automaticamente a janela

        window.setLocationRelativeTo(null); // centraliza a janela
        window.setVisible(true); // define a janela com visível

        gamePanel.setupGame(); // chama o método para deifinir algumas coisas no jogo
        gamePanel.starGameThread(); // inicia a Thread do jogo
    }
    
}
