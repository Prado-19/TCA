package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Key extends Entity {

    public OBJ_Key(GamePanel gp) {
        super(gp);

        type = type_pickUpOnly;
        name = "Key";
        down1 = setup("/objects/key");
        collision = true;
    }
}
