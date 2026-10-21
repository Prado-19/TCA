package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.UtilityTool;

public class TileManager {

    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][];

    public TileManager(GamePanel gp) {

        this.gp = gp;
        tile = new Tile[250];
        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();
        loadMap("/res/maps/map-mundi.txt");
    }
    public void getTileImage() {
            setup(0, "tiles/grass", false);
            setup(1, "tiles/grass-flower-white", false);
            setup(2, "tiles/grass-flower-pink", false);
            setup(3, "tiles/grass-flower-blue", false);
            setup(4, "tiles/grass-flower-pink-blue", false);
            setup(5, "tiles/grass-flower-white-blue", false);
            setup(6, "tiles/grass-stone-small", false);
            setup(7, "tiles/grass-stone-medium", false);
            setup(8, "tiles/grass-stone-big", false);
            setup(9, "tiles/grass-shadow", false);
            setup(10, "tiles/sprite-0", false);
            setup(11, "tiles/sprite-1", false);
            setup(12, "tiles/sprite-2", false);
            setup(13, "tiles/sprite-3", false);
            setup(14, "tiles/sprite-4", false);
            setup(15, "tiles/sprite-5", false);
            setup(16, "tiles/sprite-6", false);
            setup(17, "tiles/sprite-7", false);
            setup(18, "tiles/sprite-8", false);
            setup(19, "tiles/sprite-9", false);
            setup(20, "tiles/sprite-10", false);
            setup(21, "tiles/sprite-11", false);
            setup(22, "tiles/sprite-12", false);
            setup(23, "tiles/tree-1-1", true);
            setup(24, "tiles/tree-1-2", true);
            setup(25, "tiles/tree-1-3", true);
            setup(26, "tiles/tree-1-4", true);
            setup(27, "tiles/tree-1-5", true);
            setup(28, "tiles/tree-1-6", true);
            setup(29, "tiles/tree-2-1", true);
            setup(30, "tiles/tree-2-2", true);
            setup(31, "tiles/tree-2-3", true);
            setup(32, "tiles/tree-2-4", true);
            setup(33, "tiles/tree-2-5", true);
            setup(34, "tiles/tree-2-6", true);
            setup(35, "tiles/tree-2-7", true);
            setup(36, "tiles/tree-2-8", true);
            setup(37, "tiles/tree-2-9", true);
            setup(38, "tiles/tree-2-10", true);
            setup(39, "tiles/tree-2-11", true);
            setup(40, "tiles/tree-2-12", true);
            setup(41, "tiles/tree-2-13", true);
            setup(42, "tiles/tree-2-14", true);
            setup(43, "tiles/grass-brush", false);
            setup(44, "tiles/water", true);
            setup(45, "tiles/water-1", true);
            setup(46, "tiles/water-2", true);
            setup(47, "tiles/water-3", true);
            setup(48, "tiles/water-4", true);
            setup(49, "tiles/water-5", true);
            setup(50, "tiles/water-6", true);
            setup(51, "tiles/water-7", true);
            setup(52, "tiles/water-8", true);
            setup(53, "tiles/water-9", true);
            setup(54, "tiles/water-10", true);
            setup(55, "tiles-interactive/trunk", true);

    }

    public void setup(int index, String imageName, boolean collision) {
        UtilityTool uTool = new UtilityTool();

        try {
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/res/" + imageName + ".png"));
            tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath) {

        try {
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;

            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                
                String line = br.readLine();

                if (line != null) {
                    String numbers[] = line.split(" ");

                    while (col < gp.maxWorldCol) {

                        int num = Integer.parseInt(numbers[col]);

                        mapTileNum[col][row] = num;
                        col++;
                    }
                    if (col == gp.maxWorldCol) {
                        col = 0;
                        row++;
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void draw(Graphics2D g2) {

        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

            int tileNum = mapTileNum[worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;
            
            if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
                worldY + gp.tileSize > gp.player.worldY - gp.player.screenY && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

                g2.drawImage(tile[tileNum].image, screenX, screenY, null);
            }
            worldCol++;

            if (worldCol == gp.maxWorldCol) {
                worldCol = 0;
                worldRow++;
            }
        }
    }
}
