package object;

import entity.Entity;
import main.GamePanel;

public class ObjNewspaper extends Entity{

    public ObjNewspaper(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Jornal";
        down1 = setup("/objects/newspaper");
        description = name + ": é utilizado para ler\nnotícias.";
    }
}
