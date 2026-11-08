package main;

import entity.NPC_Merchant;
import entity.NPC_OldMan;
import object.OBJ_Bed_1;
import object.OBJ_Bed_2;
import object.OBJ_Coin_Gold;
import object.OBJ_Coin_Silver;
import object.OBJ_Key_Blue;
import object.OBJ_Key_Gray;
import object.OBJ_Key_Green;
import object.OBJ_Key_Yellow;
import object.OBJ_MagnifyingGlass;
import object.OBJ_NewsPaper;
import object.OBJ_Newspaper_Large;
import tile_interactive.IT_DryTree;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject () {
        // MAPA 0
        int i = 0;
        int mapNum = 0;
        gp.obj[mapNum][i] = new OBJ_Key_Yellow(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 10;
        gp.obj[mapNum][i].worldY = gp.tileSize * 10;
        i++;

        gp.obj[mapNum][i] = new OBJ_NewsPaper(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 15;
        gp.obj[mapNum][i].worldY = gp.tileSize * 15;
        i++;

        gp.obj[mapNum][i] = new OBJ_Newspaper_Large(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 15;
        gp.obj[mapNum][i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[mapNum][i] = new OBJ_Key_Blue(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 15;
        gp.obj[mapNum][i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[mapNum][i] = new OBJ_Key_Gray(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 20;
        gp.obj[mapNum][i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[mapNum][i] = new OBJ_Key_Green(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 22;
        gp.obj[mapNum][i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[mapNum][i] = new OBJ_Key_Yellow(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 10;
        gp.obj[mapNum][i].worldY = gp.tileSize * 15;
        i++;

        gp.obj[mapNum][i] = new OBJ_Coin_Silver(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 15;
        gp.obj[mapNum][i].worldY = gp.tileSize * 12;
        i++;

        gp.obj[mapNum][i] = new OBJ_Coin_Gold(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 13;
        gp.obj[mapNum][i].worldY = gp.tileSize * 11;
        i++;

        gp.obj[mapNum][i] = new OBJ_MagnifyingGlass(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 20;
        gp.obj[mapNum][i].worldY = gp.tileSize * 16;
        i++;

        // MAPA 1
        i = 0;
        mapNum++;
        gp.obj[mapNum][i] = new OBJ_Bed_1(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 1;
        gp.obj[mapNum][i].worldY = gp.tileSize * 3;
        i++;

        gp.obj[mapNum][i] = new OBJ_Bed_2(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 2;
        gp.obj[mapNum][i].worldY = gp.tileSize * 3;
    }

    public void setNPC() {
        // MAPA 0
        int i = 0;
        int mapNum = 0;
        gp.npc[mapNum][i] = new NPC_OldMan(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 15;
        gp.npc[mapNum][i].worldY = gp.tileSize * 12;
        i++;

        gp.npc[mapNum][i] = new NPC_OldMan(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 9;
        gp.npc[mapNum][i].worldY = gp.tileSize * 9;
        i++;

        // MAPA 1
        i = 0;
        mapNum++;
        gp.npc[mapNum][i] = new NPC_Merchant(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 5;
        gp.npc[mapNum][i].worldY = gp.tileSize * 5;
        i++;
    }

    public void setInteractiveTile() {
        // MAPA 0
        int i = 0;
        int mapNum = 0;
        gp.iTile[mapNum][i] = new IT_DryTree(gp, 4, 4);
        i++;

        gp.iTile[mapNum][i] = new IT_DryTree(gp, 5, 4);
        i++;

        gp.iTile[mapNum][i] = new IT_DryTree(gp, 6, 4);
        i++;

        gp.iTile[mapNum][i] = new IT_DryTree(gp, 7, 4);
        i++;

        // MAPA 1
    }
}
