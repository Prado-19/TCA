package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key_Gray extends Entity{

    public OBJ_Key_Gray(GamePanel gp) {
        super(gp);

        type = type_excisable;
        name = "Key Gray";
        down1 = setup("/objects/key_gray");
        price = 1;
    }
}
