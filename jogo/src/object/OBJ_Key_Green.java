package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key_Green extends Entity{

    public OBJ_Key_Green(GamePanel gp) {
        super(gp);

        type = type_excisable;
        name = "Key Green";
        down1 = setup("/objects/key_green");
        price = 1;
    }
}
