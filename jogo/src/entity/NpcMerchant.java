package entity;

import main.GamePanel;
import object.ObjKeyBlue;
import object.ObjKeyGray;
import object.ObjKeyGreen;
import object.ObjKeyYellow;

public class NpcMerchant extends Entity{

    public NpcMerchant(GamePanel gp) {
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
        // ITENS PARA VENDA
        inventory.add(new ObjKeyYellow(gp));
        inventory.add(new ObjKeyGreen(gp));
        inventory.add(new ObjKeyBlue(gp));
        inventory.add(new ObjKeyGray(gp));
    }

    public void speak() {
        super.speak();
        gp.gameState = gp.tradeState;
        gp.ui.npc = this;
    }
}
