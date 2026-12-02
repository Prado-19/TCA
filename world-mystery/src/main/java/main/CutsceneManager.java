package main;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;

import object.ObjKeyBlue;

public class CutsceneManager {

    // GamePanel gp;
    // Graphics2D g2;
    // public int sceneNum;
    // public int scenePhase;
    // int counter = 0;
    // float alpha = 0f;
    // int y = 0;

    // // CUTSCENE
    // public final int NA = 0;
    // public final int outro = 1;

    // public CutsceneManager(GamePanel gp) {
    //     this.gp = gp;
    // }

    // public void draw(Graphics2D g2) {
    //     this.g2 = g2;

    //     switch (sceneNum) {
    //         case outro:
    //             outraCutscene();
    //             break;
    //     }
    // }

    // public void outraCutscene() {
    //     if (scenePhase == 0) {
    //         gp.ui.npc = new ObjKeyBlue(gp);
    //         scenePhase++;
    //     }
    //     if (scenePhase == 1) {
    //         gp.ui.drawDialogueScreen(null);
    //     }
    //     if (scenePhase == 2) {
    //         if (counterReached(300) == true) {
    //             scenePhase++;
    //         }
    //     }
    //     if (scenePhase == 3) {
    //         alpha += 0.005f;
    //         if (alpha > 1f) {
    //             alpha = 1f;
    //         }
    //         drawBlackBackground(alpha);
    //         if (alpha == 1f) {
    //             alpha = 0;
    //             scenePhase++;
    //         }
    //     }
    // }

    // public boolean counterReached(int target) {
    //     boolean counterReached = false;
    //     if (counter > target) {
    //         counterReached = true;
    //         counter = 0;
    //     }
    //     return counterReached;
    // }

    // public void drawBlackBackground(float alpha) {
    //     g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
    //     g2.setColor(Color.BLACK);
    //     g2.drawRect(0, 0, gp.screenWidth, gp.screenHeight);
    //     g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    // }
}
