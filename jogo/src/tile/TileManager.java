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
        tile = new Tile[200];
        mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();
        loadMap("/res/maps/world-map.txt", 0);
        loadMap("/res/maps/world.txt", 1);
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
            setup(57, "background", true);
            setup(58, "floor-wood", false);
            setup(59, "floor-kitchen", false);
            setup(60, "house-1/interior/interior-1-1-1", true);
            setup(61, "house-1/interior/interior-1-1-2", true);
            setup(62, "house-1/interior/interior-1-1-3", true);
            setup(63, "house-1/interior/interior-1-1-4", true);
            setup(64, "house-1/interior/interior-1-1-5", true);
            setup(65, "house-1/interior/interior-1-1-6", true);
            setup(66, "house-1/interior/interior-1-2-1", true);
            setup(67, "house-1/interior/interior-1-2-2", true);
            setup(68, "house-1/interior/interior-1-2-3", true);
            setup(69, "house-1/interior/interior-1-2-4", true);
            setup(70, "house-1/interior/interior-1-2-5", true);
            setup(71, "house-1/interior/interior-1-2-6", true);
            setup(72, "house-1/interior/interior-1-2-7", true);
            setup(73, "house-1/interior/interior-1-2-8", true);
            setup(74, "house-1/interior/interior-1-3-1", true);
            setup(75, "house-1/interior/interior-1-3-2", true);
            setup(76, "house-1/interior/interior-1-3-3", true);
            setup(77, "house-1/interior/interior-1-3-4", true);
            setup(78, "house-1/interior/interior-1-3-5", false);
            setup(79, "house-1/interior/interior-1-3-6", false);
            setup(80, "house-1/interior/interior-1-3-7", true);
            setup(81, "house-1/interior/interior-1-4-1", false);
            setup(82, "house-1/interior/interior-1-4-2", false);
            setup(83, "house-1/interior/interior-1-4-3", false);
            setup(84, "house-1/interior/interior-1-4-4", false);
            setup(85, "house-1/interior/interior-1-5-1", false);
            setup(86, "house-1/interior/interior-1-5-2", true);
            setup(87, "house-1/interior/interior-1-5-3", true);
            setup(88, "house-1/interior/interior-1-5-4", false);
            setup(89, "house-1/interior/interior-1-6-1", false);
            setup(90, "house-1/interior/interior-1-6-2", false);
            setup(91, "house-1/interior/interior-1-6-3", true);
            setup(92, "house-1/interior/interior-1-6-4", true);
            setup(93, "house-1/interior/interior-1-6-5", false);
            setup(94, "house-1/interior/interior-1-7-1", false);
            setup(95, "house-1/interior/interior-1-7-2", false);
            setup(96, "house-1/interior/interior-1-7-3", false);
            setup(97, "house-1/interior/interior-1-7-4", false);
            setup(98, "house-1/interior/interior-1-8-1", false);
            setup(99, "house-1/interior/interior-1-8-2", false);
            setup(100, "house-1/interior/interior-1-8-3", false);
            setup(101, "house-1/interior/interior-1-8-4", false);
            setup(102, "house-1/interior/interior-1-9-1", true);
            setup(103, "house-1/interior/interior-1-9-2", true);
            setup(104, "house-1/interior/interior-1-9-3", true);
            setup(105, "house-1/interior/interior-1-9-4", true);
            setup(106, "house-1/interior/interior-1-9-5", true);
            setup(107, "house-1/interior/interior-1-9-6", true);
            // setup(108, "house-1/interior/interior-1-8-4", true);
            // setup(109, "house-1/interior/interior-1-8-5", true);
            // setup(110, "house-1/interior/interior-1-9-1", true);
            // setup(111, "house-1/interior/interior-1-9-2", true);
            // setup(112, "house-1/interior/interior-1-10-1", true);
            // setup(113, "house-1/interior/interior-1-10-2", true);
            // setup(114, "house-1/interior/interior-1-10-3", true);
            // setup(115, "house-1/interior/interior-1-10-4", true);
            // setup(116, "house-1/interior/interior-1-10-5", true);
            // setup(117, "house-1/interior/interior-1-10-6", true);
            // setup(118, "house-1/interior/interior-1-10-7", true);
            // setup(119, "house-1/interior/interior-1-11-1", true);
            // setup(120, "house-1/interior/interior-1-11-2", true);
            // setup(121, "house-1/interior/interior-1-11-3", true);
            // setup(122, "house-1/interior/interior-1-11-4", true);
            // setup(123, "house-1/interior/interior-1-11-5", true);
            // setup(124, "house-1/interior/interior-1-11-6", true);
            // setup(125, "house-1/interior/interior-1-11-7", true);
            // setup(126, "house-1/interior/interior-1-12-1", true);
            // setup(127, "house-1/interior/interior-1-12-2", true);
            // setup(128, "house-1/interior/interior-1-12-3", true);
            // setup(129, "house-1/interior/interior-1-12-4", true);
            // setup(130, "house-1/interior/interior-1-12-5", false);
            // setup(131, "house-1/interior/interior-1-12-6", true);
            // setup(132, "house-1/interior/interior-1-12-7", false);
            // setup(133, "house-1/interior/interior-1-13-1", true);
            // setup(134, "house-1/interior/interior-1-13-2", true);
            // setup(135, "house-1/interior/interior-1-13-3", true);
            // setup(136, "house-1/interior/interior-1-13-4", true);
            // setup(137, "house-1/interior/interior-1-13-5", false);
            // setup(138, "house-1/interior/interior-1-13-6", true);
            // setup(139, "house-1/interior/interior-1-13-7", true);
            // setup(140, "house-1/interior/interior-1-13-8", false);
            // setup(141, "house-1/interior/interior-1-13-9", false);
            // setup(142, "house-1/interior/interior-1-13-10", true);
            // setup(143, "house-1/interior/interior-1-14-1", false);
            // setup(144, "house-1/interior/interior-1-14-2", false);
            // setup(145, "house-1/interior/interior-1-14-3", false);
            // setup(146, "house-1/interior/interior-1-14-4", true);
            // setup(147, "house-1/interior/interior-1-14-5", false);
            // setup(148, "house-1/interior/interior-1-14-6", false);
            // setup(149, "house-1/interior/interior-1-14-7", true);
            // setup(150, "house-1/interior/interior-1-15-1", false);
            // setup(151, "house-1/interior/interior-1-15-2", false);
            // setup(152, "house-1/interior/interior-1-15-3", false);
            // setup(153, "house-1/interior/interior-1-15-4", false);
            // setup(154, "house-1/interior/interior-1-15-5", true);
            // setup(155, "house-1/interior/interior-1-16-1", true);
            // setup(156, "house-1/interior/interior-1-16-2", true);
            // setup(157, "house-1/interior/interior-1-16-3", true);
            // setup(158, "house-1/interior/interior-1-16-4", true);
            // setup(159, "house-1/interior/interior-1-16-5", true);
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
