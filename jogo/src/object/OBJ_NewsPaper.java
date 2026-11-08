package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_NewsPaper extends Entity{

    public OBJ_NewsPaper(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Jornal";
        down1 = setup("/objects/newspaper");
        description = name + ": é utilizado para ler\nnotícias.";
    }
}
