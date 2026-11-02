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
    public int mapTileNum[][][];

    public TileManager(GamePanel gp) {
        this.gp = gp;
        tile = new Tile[100];
        mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();
        loadMap("/res/maps/world-map.txt", 0);
        loadMap("/res/maps/world-1.txt", 1);
    }

    public void getTileImage() {
            setup(0, "grass", false);
            setup(1, "grass-flower-white", false);
            setup(2, "grass-flower-pink", false);
            setup(3, "grass-flower-blue", false);
            setup(4, "grass-flower-pink-blue", false);
            setup(5, "grass-flower-white-blue", false);
            setup(6, "grass-stone-small", false);
            setup(7, "grass-stone-medium", false);
            setup(8, "grass-stone-big", false);
            setup(9, "grass-shadow", false);
            setup(10, "sprite-0", false);
            setup(11, "sprite-1", false);
            setup(12, "sprite-2", false);
            setup(13, "sprite-3", false);
            setup(14, "sprite-4", false);
            setup(15, "sprite-5", false);
            setup(16, "sprite-6", false);
            setup(17, "sprite-7", false);
            setup(18, "sprite-8", false);
            setup(19, "sprite-9", false);
            setup(20, "sprite-10", false);
            setup(21, "sprite-11", false);
            setup(22, "sprite-12", false);
            setup(23, "tree-1-1", true);
            setup(24, "tree-1-2", true);
            setup(25, "tree-1-3", true);
            setup(26, "tree-1-4", true);
            setup(27, "tree-1-5", true);
            setup(28, "tree-1-6", true);
            setup(29, "tree-2-1", true);
            setup(30, "tree-2-2", true);
            setup(31, "tree-2-3", true);
            setup(32, "tree-2-4", true);
            setup(33, "tree-2-5", true);
            setup(34, "tree-2-6", true);
            setup(35, "tree-2-7", true);
            setup(36, "tree-2-8", true);
            setup(37, "tree-2-9", true);
            setup(38, "tree-2-10", true);
            setup(39, "tree-2-11", true);
            setup(40, "tree-2-12", true);
            setup(41, "tree-2-13", true);
            setup(42, "tree-2-14", true);
            setup(43, "grass-brush", false);
            setup(44, "water", true);
            setup(45, "water-1", true);
            setup(46, "water-2", true);
            setup(47, "water-3", true);
            setup(48, "water-4", true);
            setup(49, "water-5", true);
            setup(50, "water-6", true);
            setup(51, "water-7", true);
            setup(52, "water-8", true);
            setup(53, "water-9", true);
            setup(54, "water-10", true);
            setup(55, "trunk", true);
            setup(56, "hut", false);
            setup(57, "floor-wood-1", false);
            setup(58, "floor-wood-2", false);
            setup(59, "floor-kitchen", false);
            setup(60, "house-1/a1", false);
            setup(61, "house-1/a2", false);
            setup(62, "house-1/a3", false);
            setup(63, "house-1/a4", false);
            setup(64, "house-1/a5", false);
            setup(65, "house-1/a6", false);
            setup(66, "house-1/a7", false);
            setup(67, "house-1/a8", false);
            setup(68, "house-1/a9", false);
            setup(69, "house-1/a10", true);
            setup(70, "house-1/a11", false);
            setup(71, "house-1/a12", false);
            setup(72, "background", false);
            setup(73, "house-1/a14", false);
            setup(74, "house-1/a15", true);
            setup(75, "house-1/a16", true);
            setup(76, "house-1/a17", false);
            setup(77, "house-1/a18", false);
            setup(78, "house-1/a19", false);
            setup(79, "house-1/a20", true);
            setup(80, "house-1/a21", true);
            setup(81, "house-1/a22", false);
            setup(82, "house-1/a23", false);
            setup(83, "house-1/a24", false);
            // setup(84, "house-1/a25", true);
            // setup(85, "house-1/a26", true);
            setup(86, "house-1/a27", false);
            setup(87, "house-1/a28", false);
            setup(88, "house-1/a29", false);
            // setup(89, "e8", false);
            // setup(90, "e9", false);
            // setup(91, "e10", false);
            // setup(92, "e11", false);
            // setup(93, "e12", false);
            // setup(94, "e13", false);
            setup(95, "house-1/a13", false);
    }

    public void setup(int index, String imageName, boolean collision) {
        UtilityTool uTool = new UtilityTool();

        try {
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/" + imageName + ".png"));
            tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath, int map) {
        try {
            InputStream is = getClass().getResourceAsStream(filePath); // procura e torna legível um arquivo dentro do projeto
            BufferedReader br = new BufferedReader(new InputStreamReader(is)); // le o arquivo anterior

            int col = 0;
            int row = 0;

            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                String line = br.readLine();

                while (col < gp.maxWorldCol) {
                    String numbers[] = line.split(" ");
                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[map][col][row] = num;
                    col++;
                }

                if (col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }
            br.close();
        } catch (Exception e) {
        }
    }

    public void draw(Graphics2D g2) {
        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

            int tileNum = mapTileNum[gp.currentMap][worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;
            
            if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
                worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
                worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
                worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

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
