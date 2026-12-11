package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyGray extends Entity{

    public ObjKeyGray(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Cahve cinza";
        down1 = setup("/objects/key_gray");
        price = 1;
    }
}
