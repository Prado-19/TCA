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
        tile = new Tile[500];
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

            // ILHA
            setup(100, "100", false);
            setup(101, "101", false);
            setup(102, "102", false);
            setup(103, "103", false);
            setup(104, "104", false);
            setup(105, "105", false);
            setup(106, "106", false);
            setup(107, "107", false);
            setup(108, "108", false);
            setup(109, "109", false);
            setup(110, "110", false);
            setup(111, "111", false);
            setup(112, "112", false);
            setup(113, "113", false);
            setup(114, "114", false);
            setup(115, "115", true);
            setup(116, "116", true);
            setup(117, "117", true);
            setup(118, "118", true);
            setup(119, "119", true);
            setup(120, "120", true);
            setup(121, "121", true);
            setup(122, "122", true);
            setup(123, "123", true);
            setup(124, "124", true);
            setup(125, "125", true);
            setup(126, "126", true);
            setup(127, "127", false);
            setup(128, "128", false);
            setup(129, "129", false);
            setup(130, "130", false);
            setup(131, "131", false);
            setup(132, "132", false);
            setup(133, "133", false);
            setup(134, "134", false);
            setup(135, "135", false);
            setup(136, "136", false);
            setup(137, "137", false);
            setup(138, "138", false);
            setup(139, "139", false);
            setup(140, "140", false);
            setup(141, "141", true);
            setup(142, "142", true);
            setup(143, "143", true);
            setup(144, "144", true);
            setup(145, "145", true);
            setup(146, "146", true);
            setup(147, "147", true);
            setup(148, "148", true);
            setup(149, "149", true);
            setup(150, "150", true);
            setup(151, "151", true);
            setup(152, "152", true);
            setup(153, "153", true);
            setup(154, "154", true);
            setup(155, "155", true);
            setup(156, "156", true);
            setup(157, "157", true);
            setup(158, "158", true);
            setup(159, "159", true);
            setup(160, "160", true);
            setup(161, "161", true);
            setup(162, "162", true);
            setup(163, "163", true);
            setup(164, "164", true);
            setup(165, "165", true);
            setup(166, "166", true);
            setup(167, "167", true);
            setup(168, "168", true);
            setup(169, "169", true);
            setup(170, "170", true);
            setup(171, "171", true);
            setup(172, "172", true);
            setup(173, "173", true);
            setup(174, "174", true);
            setup(175, "175", true);
            setup(176, "176", true);
            setup(177, "177", true);
            setup(178, "178", true);
            setup(179, "179", true);
            setup(180, "180", true);
            setup(181, "181", true);
            setup(182, "182", true);
            setup(183, "183", true);
            setup(184, "184", true);
            setup(185, "185", true);
            setup(186, "186", true);
            setup(187, "187", true);
            setup(188, "188", true);
            setup(189, "189", true);
            setup(190, "190", true);
            setup(191, "191", true);
            setup(192, "192", true);
            setup(193, "193", true);
            setup(194, "194", true);
            setup(195, "195", true);
            setup(196, "196", true);
            setup(197, "197", true);
            setup(198, "198", true);
            setup(199, "199", true);
            setup(200, "200", true);
            setup(201, "201", true);
            setup(202, "202", true);
            setup(203, "203", true);
            setup(204, "204", true);
            setup(205, "205", true);
            setup(206, "206", true);
            setup(207, "207", true);
            setup(208, "208", true);
            setup(209, "209", true);
            setup(210, "210", true);
            setup(211, "211", true);
            setup(212, "212", true);
            setup(213, "213", true);
            setup(214, "214", true);
            setup(215, "215", true);
            setup(216, "216", true);
            setup(217, "217", true);
            setup(218, "218", true);
            setup(219, "219", true);
            setup(220, "220", true);
            setup(221, "221", true);
            setup(222, "222", true);
            setup(223, "223", true);
            setup(224, "224", true);
            setup(225, "225", true);
            setup(226, "226", true);
            setup(227, "227", true);
            setup(228, "228", true);
            setup(229, "229", true);
            setup(230, "230", true);
            setup(231, "231", true);
            setup(232, "232", true);
            setup(233, "233", true);
            setup(234, "234", true);
            setup(235, "235", true);
            setup(236, "236", true);
            setup(237, "237", true);
            setup(238, "238", true);
            setup(239, "239", true);
            setup(240, "240", true);
            setup(241, "241", true);
            setup(242, "242", true);
            setup(243, "243", true);
            setup(244, "244", true);
            setup(245, "245", true);
            setup(246, "246", true);
            setup(247, "247", true);
            setup(248, "248", true);
            setup(249, "249", true);
            setup(250, "250", true);
            setup(251, "251", true);
            setup(252, "252", true);
            setup(253, "253", true);
            setup(254, "254", true);
            setup(255, "255", true);
            setup(256, "256", true);
            setup(257, "257", true);
            setup(258, "258", true);
            setup(259, "259", true);
            setup(260, "260", true);
            setup(261, "261", true);
            setup(262, "262", true);
            setup(263, "263", true);
            setup(264, "264", true);
            setup(265, "265", true);
            setup(266, "266", true);
            setup(267, "267", true);
            setup(268, "268", true);
            setup(269, "269", true);
            setup(270, "270", true);
            setup(271, "271", true);
            setup(272, "272", true);
            setup(273, "273", true);
            setup(274, "274", true);
            setup(275, "275", true);
            setup(276, "276", true);
            setup(277, "277", true);
            setup(278, "278", true);
            setup(279, "279", true);
            setup(280, "280", true);
            setup(281, "281", true);
            setup(282, "282", true);

            // CASA 1
            setup(283, "283", true);
            setup(284, "284", true);
            setup(285, "285", true);
            setup(286, "286", true);
            setup(287, "287", true);
            setup(288, "288", true);
            setup(289, "289", true);
            setup(290, "290", true);
            setup(291, "291", true);
            setup(292, "292", true);
            setup(293, "293", true);
            setup(294, "294", true);
            setup(295, "295", true);
            setup(296, "296", true);
            setup(297, "297", true);
            setup(298, "298", false);
            setup(299, "299", false);
            setup(300, "300", false);
            setup(301, "301", true);
            setup(302, "302", true);
            setup(303, "303", true);
            setup(304, "304", true);
            setup(305, "305", true);
            setup(306, "306", true);
            setup(307, "307", true);
            setup(308, "308", true);
            setup(309, "309", true);
            setup(310, "310", true);
            setup(311, "311", false);
            setup(312, "312", true);
            setup(313, "313", true);
            setup(314, "314", false);
            setup(315, "315", true);
            setup(316, "316", true);
            setup(317, "317", true);
            setup(318, "318", true);
            setup(319, "319", true);
            setup(320, "320", false);
            setup(321, "321", false);
            setup(322, "322", false);
            setup(323, "323", false);
            setup(324, "324", true);
            setup(325, "325", true);
            setup(326, "326", true);
            setup(327, "327", true);
            setup(328, "328", true);
            setup(329, "329", true);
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
                    String numbers[] = line.split(",");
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
