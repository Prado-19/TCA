package main;

import entity.Entity;
import entity.Player;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.swing.JPanel;
import tile.TileManager;
import tile_interactive.InteractiveTile;

public class GamePanel extends JPanel implements Runnable{

    // SCREEN SETTINGS
    final int originalTileSize = 32; // 32x32 blocos
    final int scale = 2;

    public final int tileSize = originalTileSize * scale; // 64 blocos
    public final int maxScreenCol = 20;
    public final int maxScreenRow = 16;
    public final int screenWidth = tileSize * maxScreenCol; // 1280 pixels
    public final int screenHeight = tileSize * maxScreenRow; // 576 pixels

    // WORLD SETTINGS
    public final int maxWorldCol = 64;
    public final int maxWorldRow = 64;

    // // FOR FULL SCREEN
    // int screenWidth2 =  screenWidth;
    // int screenHeight2 = screenHeight;
    // BufferedImage tempScreen;
    // Graphics2D g2;
    public boolean fullScreenOn = false;

    // FPS
    int FPS = 60;

    // SYSTEM
    TileManager tileM = new TileManager(this);
    public KeyHandler keyH = new KeyHandler(this);
    Sound music = new Sound();
    Sound se = new Sound();
    public CollisionChecker cChecker = new CollisionChecker(this);
    public AssetSetter aSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    public EventHandler eHandler = new EventHandler(this);
    Thread gameThread;

    // ENTITY AND OBJECT
    public Player player = new Player(this,keyH);
    public Entity obj[] = new Entity[10];
    public Entity npc[] = new Entity[10];
    public InteractiveTile iTile[] = new InteractiveTile[10];
    ArrayList<Entity> entityList = new ArrayList<>();

    // GAME STATE
    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;
    public final int characterState = 4;
    public final int optionsState = 5;

    public GamePanel() {

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void setupGame() {

        aSetter.setObject();
        aSetter.setNPC();
        aSetter.setInteractiveTile();
        gameState = titleState;

        // tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        // g2 = (Graphics2D)tempScreen.getGraphics();

        // setFullScreen();
    }

    // public void setFullScreen() {
    //     // GET LOCAL SCREEN DEVICE
    //     GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    //     GraphicsDevice gd = ge.getDefaultScreenDevice();
    //     gd.setFullScreenWindow(App.window);

    //     // GET FULL SCREEN WIDTH AND HEIGHT
    //     screenWidth2 = App.window.getWidth();
    //     screenHeight2 = App.window.getHeight(); 
    // }

    public void starGameThread() {

        gameThread = new Thread(this);
        gameThread.start();
    }

    public void run() {

        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while (gameThread != null) {
            
            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                // drawToTempScreen();
                // drawToScreen();
                repaint();
                delta--;
                drawCount++;
            }

            if (timer >= 1000000000) {
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public void update() {
        if (gameState == playState) {
            // PLAYER
            player.update();

            // NPC
            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null) {
                    npc[i].update();
                }
            }
            for (int i = 0; i < iTile.length; i++) {
                if (iTile[i] != null) {
                    iTile[i].update();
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

        // TITLE SCREEN
        if (gameState == titleState) {
            ui.draw(g2);
        }
        // OTHERS
        else {
            // TILE
            tileM.draw(g2);

            // INTERACTIVE TILE
            for (int i = 0; i < iTile.length; i++) {
                if (iTile[i] != null) {
                    iTile[i].draw(g2);
                }
            }

            // ADD ENTITIES TO THE LIST
            entityList.add(player);

            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null) {
                    entityList.add(npc[i]);
                }
            }

            for (int i = 0; i < obj.length; i++) {
                if (obj[i] != null) {
                    entityList.add(obj[i]);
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

        g2.dispose();
    }

    // public void drawToTempScreen() {
    //     // DEBUG
    //     long drawStart = 0;
    //     if (keyH.showDebugText == true) {
    //         drawStart = System.nanoTime();
    //     }

    //     // TITLE SCREEN
    //     if (gameState == titleState) {
    //         ui.draw(g2);
    //     }
    //     // OTHERS
    //     else {
    //         // TILE
    //         tileM.draw(g2);

    //         // INTERACTIVE TILE
    //         for (int i = 0; i < iTile.length; i++) {
    //             if (iTile[i] != null) {
    //                 iTile[i].draw(g2);
    //             }
    //         }

    //         // ADD ENTITIES TO THE LIST
    //         entityList.add(player);

    //         for (int i = 0; i < npc.length; i++) {
    //             if (npc[i] != null) {
    //                 entityList.add(npc[i]);
    //             }
    //         }

    //         for (int i = 0; i < obj.length; i++) {
    //             if (obj[i] != null) {
    //                 entityList.add(obj[i]);
    //             }
    //         }

    //         // SORT
    //         Collections.sort(entityList, new Comparator<Entity>(){

    //             @Override
    //             public int compare(Entity e1, Entity e2) {

    //                 int result = Integer.compare(e1.worldY, e2.worldY);
    //                 return result;
    //             }
    //         });

    //         // DRAW ENTITIES
    //         for (int i = 0; i < entityList.size(); i++) {
    //             entityList.get(i).draw(g2);
    //         }

    //         // EMPTY ENTITY LIST
    //         entityList.clear();

    //         // UI
    //         ui.draw(g2);
    //     }


    //     // DEBUG
    //     if (keyH.showDebugText == true) {
    //         long drawEnd = System.nanoTime();
    //         long passed = drawEnd - drawStart;

    //         g2.setFont(new Font("Arial", Font.PLAIN, 20));
    //         g2.setColor(Color.WHITE);
    //         int x = 10;
    //         int y = 400;
    //         int lineHeight = 20;

    //         g2.drawString("WorldX: " + player.worldX, x, y);
    //         y += lineHeight;
    //         g2.drawString("WorldY: " + player.worldY, x, y);
    //         y += lineHeight;
    //         g2.drawString("Col: " + (player.worldX + player.solidArea.x) / tileSize, x, y);
    //         y += lineHeight;
    //         g2.drawString("Row: " + (player.worldY + player.solidArea.y) / tileSize, x, y);
    //         y += lineHeight;
    //         g2.drawString("Draw Time: " + passed, x, y);
    //     }
    // }

    // public void drawToScreen() {
    //     Graphics g = getGraphics();
    //     g.drawImage(tempScreen, 0, 0, screenWidth2, screenHeight2, null);
    //     g.dispose();
    // }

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