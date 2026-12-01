package main;

import entity.NpcBald;
import entity.NpcMerchant;
import entity.NpcOldMan;
import entity.NpcPolicieOfficer;
import object.ObjKeyBlue;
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
        gp.obj[mapNum][i] = new ObjKeyBlue(gp);
        gp.obj[mapNum][i].worldX = gp.tileSize * 13;
        gp.obj[mapNum][i].worldY = gp.tileSize * 12;
        i++;

        // MAPA 1
        // i = 0;
        // mapNum++;
    }

    public void setNPC() {
        // MAPA 0
        int i = 0;
        int mapNum = 0;
        gp.npc[mapNum][i] = new NpcOldMan(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 15;
        gp.npc[mapNum][i].worldY = gp.tileSize * 12;
        i++;

        gp.npc[mapNum][i] = new NpcOldMan(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 9;
        gp.npc[mapNum][i].worldY = gp.tileSize * 9;
        i++;

        gp.npc[mapNum][i] = new NpcPolicieOfficer(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 13;
        gp.npc[mapNum][i].worldY = gp.tileSize * 9;
        i++;

        gp.npc[mapNum][i] = new NpcBald(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 13;
        gp.npc[mapNum][i].worldY = gp.tileSize * 15;
        i++;

        // MAPA 1
        i = 0;
        mapNum++;
        gp.npc[mapNum][i] = new NpcOldMan(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 3;
        gp.npc[mapNum][i].worldY = gp.tileSize * 7;
        i++;

        gp.npc[mapNum][i] = new NpcMerchant(gp);
        gp.npc[mapNum][i].worldX = gp.tileSize * 3;
        gp.npc[mapNum][i].worldY = gp.tileSize * 7;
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
