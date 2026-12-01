package object;

import entity.Entity;
import main.GamePanel;

public class ObjKeyYellow extends Entity {

    public ObjKeyYellow(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Key Yellow";
        down1 = setup("/objects/key_yellow");
        price = 3;
        description = "bla bla bla vbla vsawfojçso\nfdafuçwrquq";
    }
}
