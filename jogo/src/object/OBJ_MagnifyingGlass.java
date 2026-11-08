package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_MagnifyingGlass extends Entity{

    public OBJ_MagnifyingGlass(GamePanel gp) {
        super(gp);
    
        type = type_usable;
        name = "Lupa";
        down1 = setup("/objects/magnifying_glass");
        description = name + ": é utilizada para ampliar\nobjetos.";
    }
}
