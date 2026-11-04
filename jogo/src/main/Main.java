package main;
import javax.swing.JFrame;

public class Main {

    public static JFrame window; 
    public static void main(String[] args) throws Exception {
        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fecha completamente a janela
        window.setResizable(false); // janela não redimencionável
        window.setTitle("WORLD MYSTERY"); // define o título da janela 

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        gamePanel.config.loadConfig();
        if (gamePanel.fullScreenOn == true) {
            window.setUndecorated(true);
        }

        window.pack(); // redimenciona automaticamente a janela

        window.setLocationRelativeTo(null); // centraliza a janela
        window.setVisible(true); // define a janela com visível

        gamePanel.setupGame(); // chama o método para deifinir algumas coisas no jogo
        gamePanel.starGameThread(); // inicia a Thread do jogo
    }
}
