package main;

import entity.NPC_OldMan;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }
    public void setObject () {
        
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
