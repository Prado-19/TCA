package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyGray extends Entity{

    public ObjKeyGray(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Key Gray";
        down1 = setup("/objects/key_gray");
        price = 1;
    }
}
