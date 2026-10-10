package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Boots extends Entity {

    public OBJ_Boots(GamePanel gp) {
        super(gp);
    
        type = type_pickUpOnly;
        name = "Boots";
        down1 = setup("/objects/boots");
        description = "[" + name + "] É uma bota.";
    }
}
