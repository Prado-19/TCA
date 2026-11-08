package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Coin_Silver extends Entity{

    GamePanel gp;

    public OBJ_Coin_Silver(GamePanel gp) {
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
