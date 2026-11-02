package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Bed_1 extends Entity{

    public OBJ_Bed_1(GamePanel gp) {
        super(gp);

        type = -1;
        name = "Bed A1";
        down1 = setup("/objects/bed-a1");
        collision = true;

        solidArea.x = 0;
        solidArea.y = 1;
        solidArea.width = 64;
        solidArea.height = 20;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }
}
