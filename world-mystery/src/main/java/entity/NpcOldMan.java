package entity;

import main.GamePanel;

public class NpcOldMan extends Entity{

    public NpcOldMan(GamePanel gp) {
        super(gp);
        
        direction = "down";
        speed = 1;
        exp = 3;
        name = "Old Man";
        type = type_npc;

        dialogueSet = -1;

        getImage();
        setDialogue();
    }

    public void getImage() {
        up1 = setup("/npc/oldman_up_1");
        up2 = setup("/npc/oldman_up_2");
        down1 = setup("/npc/oldman_down_1");
        down2 = setup("/npc/oldman_down_2");
        left1 = setup("/npc/oldman_left_1");
        left2 = setup("/npc/oldman_left_2");
        right1 = setup("/npc/oldman_right_1");
        right2 = setup("/npc/oldman_right_2");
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
        } else if (gp.npc[1][0] != null) {
            worldX = gp.tileSize * 12;
            worldY = gp.tileSize * 5;
            left1 = setup("/npc/oldman_left_1");
            left2 = setup("/npc/oldman_left_1");
            direction = "left";
            if (numNpc == -1) {
                numNpc = 0;
            }
        }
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
