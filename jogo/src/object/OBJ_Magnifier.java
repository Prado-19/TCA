package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Magnifier extends Entity{

    public OBJ_Magnifier(GamePanel gp) {
        super(gp);
    
        type = type_excisable;
        name = "Magnifier";
        down1 = setup("/objects/magnifier");
        description = "[" + name + "] É uma bota.";
    }
}
