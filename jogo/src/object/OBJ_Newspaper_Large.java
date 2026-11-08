package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Newspaper_Large extends Entity{
    
    public OBJ_Newspaper_Large(GamePanel gp) {
        super(gp);

        type = type_usable;
        name = "Jornal Grande";
        down1 = setup("/objects/newspaper_large");
        description = name + ": é utilizado para\nler notícias.";
    }
}
