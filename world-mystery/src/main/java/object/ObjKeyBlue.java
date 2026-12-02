package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyBlue extends Entity{

    GamePanel gp;

    public ObjKeyBlue(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_usable;
        name = "Key Blue";
        down1 = setup("/objects/key_blue");
        price = 1;
    }

    // public void setDialogue() {
    //     dialogues[0][0] = "Você é foda";
    // }

    // public boolean use(Entity entity) {
    //     gp.gameState = gp.cutsceneState;
    //     gp.csManager.sceneNum = gp.csManager.outro;
    //     return true;
    // }
}
