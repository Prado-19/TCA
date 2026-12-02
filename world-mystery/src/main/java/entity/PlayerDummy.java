package entity;

import main.GamePanel;

public class PlayerDummy extends Entity{

    public static final String npcName = "Dummy";

    public PlayerDummy(GamePanel gp) {
        super(gp);

        name = npcName;
        getPlayerImage();
    }

    public void getPlayerImage() {
        up1 = setup("/player/player-up-1");
        up2 = setup("/player/player-up-2");
        up3 = setup("/player/player-up-3");
        up4 = setup("/player/player-up-2");
        up5 = setup("/player/player-up-4");
        up6 = setup("/player/player-up-5");
        up7 = setup("/player/player-up-4");
        down1 = setup("/player/player-down-1");
        down2 = setup("/player/player-down-2");
        down3 = setup("/player/player-down-3");
        down4 = setup("/player/player-down-2");
        down5 = setup("/player/player-down-4");
        down6 = setup("/player/player-down-5");
        down7 = setup("/player/player-down-4");
        left1 = setup("/player/player-left-1");
        left2 = setup("/player/player-left-2");
        left3 = setup("/player/player-left-3");
        left4 = setup("/player/player-left-2");
        left5 = setup("/player/player-left-4");
        left6 = setup("/player/player-left-5");
        left7 = setup("/player/player-left-4");
        right1 = setup("/player/player-right-1");
        right2 = setup("/player/player-right-2");
        right3 = setup("/player/player-right-3");
        right4 = setup("/player/player-right-2");
        right5 = setup("/player/player-right-4");
        right6 = setup("/player/player-right-5");
        right7 = setup("/player/player-right-4");
    }
}
