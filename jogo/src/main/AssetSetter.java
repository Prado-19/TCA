package main;

import entity.NPC_OldMan;
import object.OBJ_Coin_Gold;
import object.OBJ_Coin_Silver;
import object.OBJ_Key_Blue;
import object.OBJ_Key_Gray;
import object.OBJ_Key_Green;
import object.OBJ_Key_Yellow;
import object.OBJ_Large_Newspaper;
import object.OBJ_Magnifier;
import object.OBJ_NewsPaper;
import tile_interactive.IT_DryTree;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject () {
        int i = 0;

        gp.obj[i] = new OBJ_Key_Yellow(gp);
        gp.obj[i].worldX = gp.tileSize * 10;
        gp.obj[i].worldY = gp.tileSize * 10;
        i++;

        gp.obj[i] = new OBJ_NewsPaper(gp);
        gp.obj[i].worldX = gp.tileSize * 15;
        gp.obj[i].worldY = gp.tileSize * 15;
        i++;

        gp.obj[i] = new OBJ_Large_Newspaper(gp);
        gp.obj[i].worldX = gp.tileSize * 15;
        gp.obj[i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[i] = new OBJ_Key_Blue(gp);
        gp.obj[i].worldX = gp.tileSize * 15;
        gp.obj[i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[i] = new OBJ_Key_Gray(gp);
        gp.obj[i].worldX = gp.tileSize * 20;
        gp.obj[i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[i] = new OBJ_Key_Green(gp);
        gp.obj[i].worldX = gp.tileSize * 22;
        gp.obj[i].worldY = gp.tileSize * 19;
        i++;

        gp.obj[i] = new OBJ_Key_Yellow(gp);
        gp.obj[i].worldX = gp.tileSize * 10;
        gp.obj[i].worldY = gp.tileSize * 15;
        i++;

        gp.obj[i] = new OBJ_Coin_Silver(gp);
        gp.obj[i].worldX = gp.tileSize * 15;
        gp.obj[i].worldY = gp.tileSize * 12;
        i++;

        gp.obj[i] = new OBJ_Coin_Gold(gp);
        gp.obj[i].worldX = gp.tileSize * 13;
        gp.obj[i].worldY = gp.tileSize * 11;
        i++;

        gp.obj[i] = new OBJ_Magnifier(gp);
        gp.obj[i].worldX = gp.tileSize * 20;
        gp.obj[i].worldY = gp.tileSize * 16;
        i++;
    }

    public void setNPC() {
        int i = 0;

        gp.npc[i] = new NPC_OldMan(gp);
        gp.npc[i].worldX = gp.tileSize * 15;
        gp.npc[i].worldY = gp.tileSize * 12;
        i++;

        gp.npc[i] = new NPC_OldMan(gp);
        gp.npc[i].worldX = gp.tileSize * 9;
        gp.npc[i].worldY = gp.tileSize * 9;
        i++;
    }

    public void setInteractiveTile() {
        int i = 0;

        gp.iTile[i] = new IT_DryTree(gp, 4, 4);
        i++;

        gp.iTile[i] = new IT_DryTree(gp, 5, 4);
        i++;

        gp.iTile[i] = new IT_DryTree(gp, 6, 4);
        i++;

        gp.iTile[i] = new IT_DryTree(gp, 7, 4);
        i++;
    }
}
