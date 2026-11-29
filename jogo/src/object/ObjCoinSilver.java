package object;

import entity.Entity;
import main.GamePanel;

public class ObjCoinSilver extends Entity{

    GamePanel gp;

    public ObjCoinSilver(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickUpOnly;
        name = "Moeda de Prata";
        down1 = setup("/objects/coin_silver");
        value = 1;
    }

    public void use(Entity entity) {
        gp.ui.addMessage("Moeda de Prata + " + value);
        gp.player.coin += value;
    }
}
