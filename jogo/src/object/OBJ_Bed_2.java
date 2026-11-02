package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Bed_2 extends Entity{

    public OBJ_Bed_2(GamePanel gp) {
        super(gp);

        type = -1;
        name = "Bed A2";
        down1 = setup("/objects/bed-a2");
        collision = true;

        solidArea.x = 0;
        solidArea.y = 1;
        solidArea.width = 64;
        solidArea.height = 20;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }
}
