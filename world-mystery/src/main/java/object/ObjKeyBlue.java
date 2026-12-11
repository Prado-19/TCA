package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyBlue extends Entity{

    GamePanel gp;

    public ObjKeyBlue(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_usable;
        name = "Chave azul";
        down1 = setup("/objects/key_blue");
        price = 1;
    }
}
