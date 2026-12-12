package entity;

import java.awt.Rectangle;

import main.GamePanel;

public class NpcPolicieOfficer extends Entity{

    public NpcPolicieOfficer(GamePanel gp) {
        super(gp);
        
        direction = "down";
        speed = 1;
        name = "Policie Officer";
        type = type_npc;

        dialogueSet = -1;

        // ÁREA DE COLISÃO
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 20;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 48;
        solidArea.height = 36;

        getImage();
        setDialogue();
    }

    public void getImage() {
        up1 = setup("/npc/policie-officer-up-1");
        up2 = setup("/npc/policie-officer-up-2");
        up3 = setup("/npc/policie-officer-up-3");
        up4 = setup("/npc/policie-officer-up-2");
        up5 = setup("/npc/policie-officer-up-4");
        up6 = setup("/npc/policie-officer-up-5");
        up7 = setup("/npc/policie-officer-up-4");
        down1 = setup("/npc/policie-officer-down-1");
        down2 = setup("/npc/policie-officer-down-2");
        down3 = setup("/npc/policie-officer-down-3");
        down4 = setup("/npc/policie-officer-down-2");
        down5 = setup("/npc/policie-officer-down-4");
        down6 = setup("/npc/policie-officer-down-5");
        down7 = setup("/npc/policie-officer-down-4");
        left1 = setup("/npc/policie-officer-left-1");
        left2 = setup("/npc/policie-officer-left-2");
        left3 = setup("/npc/policie-officer-left-3");
        left4 = setup("/npc/policie-officer-left-2");
        left5 = setup("/npc/policie-officer-left-4");
        left6 = setup("/npc/policie-officer-left-5");
        left7 = setup("/npc/policie-officer-left-4");
        right1 = setup("/npc/policie-officer-right-1");
        right2 = setup("/npc/policie-officer-right-2");
        right3 = setup("/npc/policie-officer-right-3");
        right4 = setup("/npc/policie-officer-right-2");
        right5 = setup("/npc/policie-officer-right-4");
        right6 = setup("/npc/policie-officer-right-5");
        right7 = setup("/npc/policie-officer-right-4");
    }

    public void setDialogue() {
        dialogues[0][0] = "Jornal";
        dialogues[0][1] = "Outro texto";

        dialogues[1][0] = "Novo texto";
    }

    public void setAction() {
        if (gp.currentMap == 0) {
            if (onPath == true) {
                // define o caminho do npc específico
                // int goalCol = 5;
                // int goalRow = 21;

                // define o caminho do npc para o jogador
                searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
            } else {
                getRandomDirection();
            }
        } 
        // else if (gp.npc[1][0] != null) {
        //     worldX = gp.tileSize * 12;
        //     worldY = gp.tileSize * 5;
        //     left1 = setup("/npc/oldman_left_1");
        //     left2 = setup("/npc/oldman_left_1");
        //     direction = "left";
        //     if (numNpc == -1) {
        //         numNpc = 0;
        //     }
        // }
    }

    public void speak() {
        facePlayer();
        startDialogue(this, dialogueSet);
        gp.ui.npc = this;
        dialogueSet++;

        if (dialogues[dialogueSet][0] == null) {
            // dialogueSet = 0;
            dialogueSet--;
        }
    //    onPath = true;
    }
}
