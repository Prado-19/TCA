package main;

import entity.NPC_OldMan;
import object.OBJ_Key;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }
    public void setObject () {
        int i = 0;

        gp.obj[i] = new OBJ_Key(gp);
        gp.obj[i].worldX = gp.tileSize * 1;
        gp.obj[i].worldY = gp.tileSize * 1;
        i++;
    }

    public void setNPC() {
        int i = 0;

        gp.npc[i] = new NPC_OldMan(gp);
        gp.npc[i].worldX = gp.tileSize * 10;
        gp.npc[i].worldY = gp.tileSize * 12;
        i++;

        gp.npc[i] = new NPC_OldMan(gp);
        gp.npc[i].worldX = gp.tileSize * 9;
        gp.npc[i].worldY = gp.tileSize * 9;
        i++;
    }
}
