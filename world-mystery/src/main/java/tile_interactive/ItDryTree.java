package tile_interactive;

import main.GamePanel;

public class ItDryTree extends InteractiveTile{

    GamePanel gp;

    public ItDryTree(GamePanel gp, int col, int row) {
        super(gp, col, row);
        this.gp = gp;

        this.worldX = gp.tileSize * col;
        this.worldY = gp.tileSize * row;

        down1 = setup("/tiles-interactive/drytree");
        destructible = true;
    }

    public InteractiveTile getDestroyedForm() {
        InteractiveTile tile = new ItTrunk(gp, worldX / gp.tileSize, worldY / gp.tileSize);
        return tile;
    }
}
