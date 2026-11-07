package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key_Blue extends Entity{

    public OBJ_Key_Blue(GamePanel gp) {
        super(gp);

        type = type_excisable;
        name = "Key Blue";
        down1 = setup("/objects/key_blue");
        price = 1;
    }
}
