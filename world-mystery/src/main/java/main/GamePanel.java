package main;

import java.awt.Button;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextField;

import ai.PathFinder;
import entity.Entity;
import entity.Player;
import tile.Map;
import tile.TileManager;
import tile_interactive.InteractiveTile;

public class GamePanel extends JPanel implements Runnable { // herda os atributos/métodos do JPanel e define uma tarefa para ser executada em paralelo

    // CONFIGURAÇÕES TELA
    final int originalTileSize = 32; // tamanho original dos blocos do jogo 32x32
    final int scale = 2; // escala do jogo 2
    public final int tileSize = originalTileSize * scale; // tamanho final do bloco do jogo 64x64
    public final int maxScreenCol = 20; // colunas máximas da tela 20
    public final int maxScreenRow = 15; // linhas máximas da tela 15
    public final int screenWidth = tileSize * maxScreenCol; // largura máxima da tela 1280 pixels
    public final int screenHeight = tileSize * maxScreenRow; // altura máxima da tela 960 pixels

    // CONFIGURAÇÕES WORLD
    public final int maxWorldCol = 100; // quantidade de blocos na coluna
    public final int maxWorldRow = 100; // quantidade de blocos na linha
    public final int maxMap = 10; // quantidade de mapas 
    public int currentMap = 0; // mapa atual

    // FPS
    int FPS = 60;

    // SYSTEM
    public KeyHandler keyH = new KeyHandler(this);
    public CollisionChecker cChecker = new CollisionChecker(this);
    public AssetSetter aSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    public EventHandler eHandler = new EventHandler(this);
    public TileManager tileM = new TileManager(this);
    public PathFinder pFinder = new PathFinder(this);
    Sound music = new Sound();
    public Sound se = new Sound();
    Map map = new Map(this);
    // public CutsceneManager csManager = new CutsceneManager(this);
    Thread gameThread;

    // ENTITY AND OBJECT
    public Player player = new Player(this, keyH);
    public Entity obj[][] = new Entity[maxMap][20];
    public Entity npc[][] = new Entity[maxMap][10];
    public InteractiveTile iTile[][] = new InteractiveTile[maxMap][10];
    public ArrayList<Entity> entityList = new ArrayList<>();

    // GAME STATE
    public int gameState;
    public final int homeState = 0;
    public final int titleState = 1;
    public final int helpState = 2;
    public final int playState = 3;
    public final int createCharacterState = 4;
    public final int pauseState = 14;
    public final int dialogueState = 13;
    public final int characterInventoryState = 5;
    public final int optionsState = 6;
    public final int transitionState = 7;
    public final int tradeState = 8;
    public final int investigationState = 9;
    public final int mapState = 10;
    public final int cutsceneState = 11;
    public final int loadGameState = 12;
    
    public final int readPapersState = 15;


    public JTextField campoNomeUI;
    public JRadioButton campoGeneroHomemUI;
    public JRadioButton campoGeneroMulherUI;
    public ButtonGroup campoGeneroUI;
    public JSlider campoCorUI;
    public JButton botaoConfirmar;

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight)); // tamanho sugerido da janela
        this.setBackground(Color.BLACK); // cor de fundo da tela do jogo
        this.setDoubleBuffered(true); // remove as piscadas na tela
        this.addKeyListener(keyH); // reconhece a entrada de teclas
        this.setFocusable(true); // coloca a janela como selecionada pelo usuário
        this.setLayout(null);

        campoNomeUI = new JTextField();
        campoNomeUI.setBounds(tileSize * 6, tileSize * 5, tileSize * 4, tileSize / 2); // tamanho do botão
        campoNomeUI.setFont(ui.C059_20); // fonte
        campoNomeUI.setBackground(ui.outra); // fundo escuro
        campoNomeUI.setForeground(Color.WHITE); // texto branco
        campoNomeUI.setCaretColor(Color.WHITE); // barrinha que pisca branca
        campoNomeUI.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ui.sombra, 1),BorderFactory.createEmptyBorder(5, 8, 1, 8)));
        campoNomeUI.setVisible(false);

        ImageIcon manNormal = new ImageIcon(getClass().getResource("/res/icon/man1.png"));
        ImageIcon womanNormal = new ImageIcon(getClass().getResource("/res/icon/woman1.png"));
        ImageIcon manSelecionado = new ImageIcon(getClass().getResource("/res/icon/man2.png"));
        ImageIcon womanSelecionado = new ImageIcon(getClass().getResource("/res/icon/woman2.png"));

        campoGeneroHomemUI = new JRadioButton(manNormal);
        campoGeneroHomemUI.setSelectedIcon(manSelecionado);
        campoGeneroHomemUI.setBounds(tileSize * 6, tileSize * 7, tileSize, tileSize);
        campoGeneroHomemUI.setVisible(false);
        campoGeneroHomemUI.setOpaque(false);
        campoGeneroHomemUI.setBorder(null);

        campoGeneroMulherUI = new JRadioButton(womanNormal);
        campoGeneroMulherUI.setSelectedIcon(womanSelecionado);
        campoGeneroMulherUI.setBounds(tileSize * 8, tileSize * 7, tileSize, tileSize);
        campoGeneroMulherUI.setVisible(false);
        campoGeneroMulherUI.setOpaque(false);
        campoGeneroMulherUI.setBorder(null);

        campoGeneroUI = new ButtonGroup();
        campoGeneroUI.add(campoGeneroHomemUI);
        campoGeneroUI.add(campoGeneroMulherUI);

        campoCorUI = new JSlider(1, 4, 1);
        campoCorUI.setBounds(tileSize * 6, tileSize * 8 + tileSize / 2 + tileSize / 4, tileSize * 4, tileSize);
        campoCorUI.setMajorTickSpacing(1);
        campoCorUI.setPaintTicks(true);
        campoCorUI.setOpaque(false);
        campoCorUI.setVisible(false);
        campoCorUI.setBorder(null);
        campoCorUI.setFont(ui.C059_20);
        campoCorUI.setBackground(ui.outra);
        campoCorUI.setForeground(Color.WHITE);
        campoCorUI.setFocusable(false);

        botaoConfirmar = new JButton("CONFIRMAR");
        botaoConfirmar.setBounds(tileSize * 8, tileSize * 10, tileSize, tileSize);
        botaoConfirmar.setVisible(false);
        botaoConfirmar.addActionListener(e -> {
            String a = campoNomeUI.getText().trim();
            String b = "";
            if (campoGeneroHomemUI.isSelected()) {
                b = "Homem";
            } else if (campoGeneroMulherUI.isSelected()) {
                b = "Mulher";
            }
            int c = campoCorUI.getValue();
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
        });

        this.add(campoNomeUI);
        this.add(campoGeneroHomemUI);
        this.add(campoGeneroMulherUI);
        this.add(campoCorUI);
        this.add(botaoConfirmar);
    }

    public void setupGame() {
        aSetter.setObject(); // chama o método para declarar e definir a posição dos objetos do jogo
        aSetter.setNPC(); // chama o método para declarar e definir a posição inicial dos NPCs do jogo
        aSetter.setInteractiveTile(); // chama o método para declarar e definir a posição dos blocos com interação do jogo
        gameState = homeState; // define o estado inicial do jogo
    }

    public void starGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    // LOOP DO JOGO
    @Override
    public void run() {
        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;
            
            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    public void update() {
        if (gameState == playState) {
            // PLAYER
            player.update();

            // NPC
            for (int i = 0; i < npc[1].length; i++) {
                if (npc[currentMap][i] != null) {
                    npc[currentMap][i].update();
                }
            }
            for (int i = 0; i < iTile[1].length; i++) {
                if (iTile[currentMap][i] != null) {
                    iTile[currentMap][i].update();
                }
            }
        }
        if (gameState == pauseState) {
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;

        // DEBUG
        long drawStart = 0;
        if (keyH.showDebugText == true) {
            drawStart = System.nanoTime();
        }

        // HOME SCREEN
        if (gameState == homeState) {
            ui.draw(g2);
        }
        // HELP SCREEN
        else if (gameState == helpState) {
            ui.draw(g2);
        }
        // MAP SCREEN
        else if (gameState == mapState) {
            map.drawFullMapScreen(g2);
        }
        // OTHERS
        else {
            // TILE
            tileM.draw(g2);

            // INTERACTIVE TILE
            for (int i = 0; i < iTile[1].length; i++) {
                if (iTile[currentMap][i] != null) {
                    iTile[currentMap][i].draw(g2);
                }
            }

            // ADD ENTITIES TO THE LIST
            entityList.add(player);

            for (int i = 0; i < npc[1].length; i++) {
                if (npc[currentMap][i] != null) {
                    entityList.add(npc[currentMap][i]);
                }
            }

            for (int i = 0; i < obj[1].length; i++) {
                if (obj[currentMap][i] != null) {
                    entityList.add(obj[currentMap][i]);
                }
            }

            // SORT
            Collections.sort(entityList, new Comparator<Entity>(){

                @Override
                public int compare(Entity e1, Entity e2) {

                    int result = Integer.compare(e1.worldY, e2.worldY);
                    return result;
                }
            });

            // DRAW ENTITIES
            for (int i = 0; i < entityList.size(); i++) {
                entityList.get(i).draw(g2);
            }

            // EMPTY ENTITY LIST
            entityList.clear();

            // MINI MAP
            map.drawMiniMap(g2);

            // CUTSCENE
            // csManager.draw(g2);

            // UI
            ui.draw(g2);
        }


        // DEBUG
        if (keyH.showDebugText == true) {
            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;

            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.setColor(Color.WHITE);
            int x = 10;
            int y = 400;
            int lineHeight = 20;

            g2.drawString("WorldX: " + player.worldX, x, y);
            y += lineHeight;
            g2.drawString("WorldY: " + player.worldY, x, y);
            y += lineHeight;
            g2.drawString("Col: " + (player.worldX + player.solidArea.x) / tileSize, x, y);
            y += lineHeight;
            g2.drawString("Row: " + (player.worldY + player.solidArea.y) / tileSize, x, y);
            y += lineHeight;
            g2.drawString("Draw Time: " + passed, x, y);
        }

        super.paintChildren(g);

        g2.dispose();
    }

    public void removeTempEntity() {
        for (int mapNum = 0; mapNum < maxMap; mapNum++) {
            for (int i = 0; i < obj[1].length; i++) {
                if (obj[maxMap][i] != null && obj[mapNum][i].temp == true) {
                    obj[mapNum][i] = null;
                }
            }
        }
    }

    public void playMusic(int i) {
        music.setFile(i);
        music.play();
        music.loop();
    }

    public void stopMusic() {
        music.stop();
    }

    public void playSE(int i) {
        se.setFile(i);
        se.play();
    }
}