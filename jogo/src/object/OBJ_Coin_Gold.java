package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Coin_Gold extends Entity{

    GamePanel gp;

    public OBJ_Coin_Gold(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickUpOnly;
        name = "Gold Coin";
        value = 3;
        down1 = setup("/objects/coin_gold");
    }

    public void use(Entity entity) {
        gp.ui.addMessage("Gold Coin + " + value);
        gp.player.coin += value;
        
    }
}
