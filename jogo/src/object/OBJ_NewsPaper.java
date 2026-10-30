package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_NewsPaper extends Entity{

    public OBJ_NewsPaper(GamePanel gp) {
        super(gp);

        type = type_excisable;
        name = "Newspaper";
        down1 = setup("/objects/newspaper");
    }
}
