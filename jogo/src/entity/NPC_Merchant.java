package entity;

import main.GamePanel;
import object.OBJ_Key_Blue;
import object.OBJ_Key_Gray;
import object.OBJ_Key_Green;
import object.OBJ_Key_Yellow;

public class NPC_Merchant extends Entity{

    public NPC_Merchant(GamePanel gp) {
        super(gp);
        
        direction = "down";
        speed = 1;
        exp = 3;
        name = "Merchant";

        getImage();
        setDialogue();
        setItems();
    }

    @Override
    public void setAction() {
        super.setAction();
    }

    public void getImage() {
        up1 = setup("/npc/merchant_down_1");
        up2 = setup("/npc/merchant_down_2");
        down1 = setup("/npc/merchant_down_1");
        down2 = setup("/npc/merchant_down_2");
        left1 = setup("/npc/merchant_down_1");
        left2 = setup("/npc/merchant_down_2");
        right1 = setup("/npc/merchant_down_1");
        right2 = setup("/npc/merchant_down_2");
    }

    public void setDialogue() {

        dialogues[0] = "Não faço ideia do q colocar";
    }

    public void setItems() {
        inventory.add(new OBJ_Key_Yellow(gp));
        inventory.add(new OBJ_Key_Green(gp));
        inventory.add(new OBJ_Key_Blue(gp));
        inventory.add(new OBJ_Key_Gray(gp));
    }

    public void speak() {
        super.speak();
        gp.gameState = gp.tradeState;
        gp.ui.npc = this;
    }
}
