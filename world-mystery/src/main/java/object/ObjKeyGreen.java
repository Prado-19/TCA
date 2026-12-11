package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyGreen extends Entity{

    public ObjKeyGreen(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Chave verde";
        down1 = setup("/objects/key_green");
        price = 1;
    }
}
