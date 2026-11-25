package entity;

import java.util.Random;
import main.GamePanel;
public class NPC_OldMan extends Entity{

    public NPC_OldMan(GamePanel gp) {
        super(gp);
        
        direction = "down";
        speed = 1;
        exp = 3;
        name = "Old Man";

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

        dialogues[0] = "Oi Isabeli";
        dialogues[1] = "O Daniel só falou pra avisar que\nele te ama muito muitão!";
        dialogues[2] = "Ele te ama muito!";
    }

    public void setAction() {
        if (gp.currentMap == 0) {
            if (onPath == true) {
                // define o caminho do npc específico
                // int goalCol = 5;
                // int goalRow = 21;

                // define o caminho do npc para o jogador
                int goalCol = (gp.player.worldX + gp.player.solidArea.x) / gp.tileSize;
                int goalRow = (gp.player.worldY + gp.player.solidArea.y) / gp.tileSize;

                searchPath(goalCol, goalRow);
            } else {
                actionLockCounter++;
                if (actionLockCounter == 120) {
                    Random random = new Random();
                    int i = random.nextInt(100) + 1;

                    if (i <= 25) {
                        direction = "up";
                    }
                    if (i > 25 && i <= 50) {
                        direction = "down";
                    }
                    if (i > 50 && i <= 75) {
                        direction = "left";
                    }
                    if (i > 75 && i <= 100) {
                        direction = "right";
                    }
                    actionLockCounter = 0;
                }
            }
        } else if (gp.currentMap == 1) {
            worldX = gp.tileSize * 12;
            worldY = gp.tileSize * 5;
            left1 = setup("/npc/oldman_left_1");
            left2 = setup("/npc/oldman_left_1");
            direction = "left";
        }
    }

    public void speak() {
       super.speak();

       onPath = true;
    }
}
