package main;
import javax.swing.JFrame;

public class App {

    public static JFrame window; 
    public static void main(String[] args) throws Exception {

        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false); // não conseguir redimencionar a janela
        window.setTitle("WORLD MYSTERY");
        // window.setUndecorated(true);

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.setupGame();
        gamePanel.starGameThread();

    }
}
