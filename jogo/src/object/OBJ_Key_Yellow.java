package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key_Yellow extends Entity {

    public OBJ_Key_Yellow(GamePanel gp) {
        super(gp);

        type = type_excisable;
        name = "Key";
        down1 = setup("/objects/key_yellow");
        price = 3;
    }
}
