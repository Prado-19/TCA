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
        dialogues[0][0] = "Não faço ideia do q colocar";

        dialogues[1][0] = "Volte Sempre.";

        dialogues[2][0] = "Você precisa de mais moedas\npara comprar isso!";

        dialogues[3][0] = "Você não pode carregar mais\nitens!";
    }

    public void setItems() {
        // ITENS PARA VENDA
        inventory.add(new ObjKeyYellow(gp));
        inventory.add(new ObjKeyGreen(gp));
        inventory.add(new ObjKeyBlue(gp));
        inventory.add(new ObjKeyGray(gp));
    }

    public void speak() {
        facePlayer();
        gp.gameState = gp.tradeState;
        gp.ui.npc = this;
    }
}
