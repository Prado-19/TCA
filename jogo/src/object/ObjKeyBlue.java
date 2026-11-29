package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyBlue extends Entity{

    public ObjKeyBlue(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Key Blue";
        down1 = setup("/objects/key_blue");
        price = 1;
    }
}
