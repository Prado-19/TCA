package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Coin_Gold extends Entity{

    GamePanel gp;

    public OBJ_Coin_Gold(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickUpOnly;
        name = "Moeda de Ouro";
        down1 = setup("/objects/coin_gold");
        value = 3;
    }

    public void use(Entity entity) {
        gp.ui.addMessage("Moeda de Ouro + " + value);
        gp.player.coin += value;
    }
}
