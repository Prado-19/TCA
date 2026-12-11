package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyYellow extends Entity {

    public ObjKeyYellow(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Chave amarela";
        down1 = setup("/objects/key_yellow");
        price = 3;
    }
}
