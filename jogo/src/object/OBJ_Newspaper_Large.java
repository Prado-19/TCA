package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Newspaper_Large extends Entity{

    GamePanel gp;
    
    public OBJ_Newspaper_Large(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_newspaper;
        name = "Jornal Grande";
        down1 = setup("/objects/newspaper_large");
        description = name + ": é utilizado para\nler notícias.";
    }

    public void use(Entity user) {
        gp.ui.currentNewspaper = 0;
        gp.gameState = gp.investigationState;
    }
}
