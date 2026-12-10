package tile;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import main.GamePanel;

public class Map extends TileManager{

    GamePanel gp;
    BufferedImage worldMap[];
    public boolean miniMapOn = true;

    public Map(GamePanel gp) {
        super(gp);
        this.gp = gp;
        createWorldMap();
    }

    public void createWorldMap() {
        worldMap = new BufferedImage[gp.maxMap];
        int worldMapWidth = gp.maxWorldCol * gp.tileSize;
        int worldMapHeight = gp.maxWorldRow * gp.tileSize;

        for (int i = 0; i < gp.maxMap; i++) {
            worldMap[i] = new BufferedImage(worldMapWidth, worldMapHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = (Graphics2D)worldMap[i].createGraphics();

            int col = 0;
            int row = 0;
            
            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                int tileNum = mapTileNum[i][col][row];
                int x = gp.tileSize * col;
                int y = gp.tileSize * row;
                g2.drawImage(tile[tileNum].image, x, y, null);

                col++;
                if (col == gp.maxWorldCol) {
                    row++;
                    col = 0;
                }
            }
            g2.dispose();
        }
    }

    public void drawFullMapScreen(Graphics2D g2) {
        // COR FUNDO
        g2.setColor(Color.BLACK);
        g2.drawRect(0, 0, gp.screenWidth, gp.screenHeight);

        // DESENAR MAPA
        int width = 900;
        int height = 900;
        int x = gp.screenWidth / 2 - width / 2;
        int y = gp.screenHeight / 2 - height / 2;
        g2.drawImage(worldMap[gp.currentMap], x, y, width, height, null);

        // DESENHAR PLAYER
        double scale = (double)(gp.tileSize * gp.maxWorldCol) / width;
        int playerX = (int)(x + gp.player.worldX / scale);
        int playerY = (int)(y + gp.player.worldY / scale);
        int playerSize = (int)(gp.tileSize / scale);
        g2.drawImage(gp.player.down1, playerX, playerY, playerSize, playerSize, null);
    }

    public void drawMiniMap(Graphics2D g2) {
        if (miniMapOn == true) {
            // DESENHAR MINI MAPA
            int width = 200;
            int height = 200;
            int x = gp.tileSize;
            int y = gp.tileSize;
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
            g2.drawImage(worldMap[gp.currentMap], x, y, width, height, null);

            // DESENHAR PLAYER
            double scale = (double)(gp.tileSize * gp.maxWorldCol) / width;
            int playerX = (int)(x + gp.player.worldX / scale);
            int playerY = (int)(y + gp.player.worldY / scale);
            int playerSize = (int)(gp.tileSize / 4);
            g2.drawImage(gp.player.down1, playerX - 8, playerY - 8, playerSize, playerSize, null);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

            // DESENHAR QUADRO
            g2.setColor(Color.BLACK);
            g2.drawRect(x, y, width , height);
        }
    }

}
