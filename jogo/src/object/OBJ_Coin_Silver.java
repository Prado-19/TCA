package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Coin_Silver extends Entity{

    GamePanel gp;

    public OBJ_Coin_Silver(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickUpOnly;
        name = "Silver Coin";
        value = 1;
        down1 = setup("/objects/coin_silver");
    }

    public void use(Entity entity) {
        gp.ui.addMessage("Silver Coin + " + value);
        gp.player.numSilverCoin += value;
    }
}
