package main;
import javax.swing.JFrame;

import jdbc.InventarioDAO;
import jdbc.ItemDAO;
import jdbc.PlayerDAO;

public class Main {

    public static JFrame window; 
    public static void main(String[] args) throws Exception {
        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fecha completamente a janela
        window.setResizable(false); // janela não redimencionável
        window.setTitle("WORLD MYSTERY"); // define o título da janela
        
        // PLAYER
        PlayerDAO playerDAO = new PlayerDAO();
        playerDAO.insert(1, 0);
        playerDAO.list();
        // playerDAO.delete(1);

        // INVENTARIO
        InventarioDAO inventarioDAO = new InventarioDAO();
        inventarioDAO.insert(25);
        inventarioDAO.list();
        // inventarioDAO.delete(1);

        // ITEM
        ItemDAO itemDAO = new ItemDAO();
        itemDAO.insert("Espada", "Arma");
        itemDAO.list();
        // itemDAO.delete(1);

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
