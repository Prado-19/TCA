package object;

import entity.Entity;
import main.GamePanel;

public class ObjMagnifyingGlass extends Entity{

    public ObjMagnifyingGlass(GamePanel gp) {
        super(gp);
    
        type = type_MagnifyingGlass;
        name = "Lupa";
        down1 = setup("/objects/magnifying_glass");
        description = name + ": é utilizada para ampliar\nobjetos.";
    }
}
