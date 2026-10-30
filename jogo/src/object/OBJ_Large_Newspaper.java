package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Large_Newspaper extends Entity{
    
    public OBJ_Large_Newspaper(GamePanel gp) {
        super(gp);

        type = type_excisable;
        name = "Large Newspaper";
        down1 = setup("/objects/large_newspaper");
    }
}
