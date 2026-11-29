package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity {

    KeyHandler keyH;
    int standCounter = 0;
    public final int screenX;
    public final int screenY;
    

    public Player(GamePanel gp, KeyHandler keyH) {
        super(gp);
        this.keyH = keyH;

        // CAMPO DE VISÃO
        screenX = gp.screenWidth / 2 - (gp.tileSize / 2);
        screenY = gp.screenHeight / 2 - (gp.tileSize / 2);

        // ÁREA DE COLISÃO
        solidArea = new Rectangle();
        solidArea.x = 14;
        solidArea.y = 20;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 36;
        solidArea.height = 44;

        name = "Player";

        setDefaultValues();
        getPlayerImage();
        setItems();
    }

    public void setDefaultValues() {
        worldX = gp.tileSize * 5; // posição inicial X do player
        worldY = gp.tileSize * 7; // posição inicial Y do player
        speed = 4; // velocidade do player
        direction = "down"; // direção inicial do player
        level = 1; // nível base do player
        nextLevelExp = 5; // quantidade de exp para o nível 2
        attack = getAttack();
        defense = getDefense();
        coin = 10;
        gp.currentMap = 1;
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

    public void draw(Graphics2D g2) {
        BufferedImage image = null;

        switch (direction) {
            case "up" -> {
                if (spriteNum == 1) {
                    image = up1;
                }
                if (spriteNum == 2) {
                    image = up2;
                }
                if (spriteNum == 3) {
                    image = up3;
                }
                if (spriteNum == 4) {
                    image = up4;
                }
                if (spriteNum == 5) {
                    image = up5;
                }
                if (spriteNum == 6) {
                    image = up6;
                }
                if (spriteNum == 7) {
                    image = up7;
                }
            }
            case "down" -> {
                if (spriteNum == 1) {
                    image = down1;
                }
                if (spriteNum == 2) {
                    image = down2;
                }
                if (spriteNum == 3) {
                    image = down3;
                }
                if (spriteNum == 4) {
                    image = down4;
                }
                if (spriteNum == 5) {
                    image = down5;
                }
                if (spriteNum == 6) {
                    image = down6;
                }
                if (spriteNum == 7) {
                    image = down7;
                }
            }
            case "left" -> {
                if (spriteNum == 1) {
                    image = left1;
                }
                if (spriteNum == 2) {
                    image = left2;
                }
                if (spriteNum == 3) {
                    image = left3;
                }
                if (spriteNum == 4) {
                    image = left4;
                }
                if (spriteNum == 5) {
                    image = left5;
                }
                if (spriteNum == 6) {
                    image = left6;
                }
                if (spriteNum == 7) {
                    image = left7;
                }
            }
            case "right" -> {
                if (spriteNum == 1) {
                    image = right1;
                }
                if (spriteNum == 2) {
                    image = right2;
                }
                if (spriteNum == 3) {
                    image = right3;
                }
                if (spriteNum == 4) {
                    image = right4;
                }
                if (spriteNum == 5) {
                    image = right5;
                }
                if (spriteNum == 6) {
                    image = right6;
                }
                if (spriteNum == 7) {
                    image = right7;
                }
            }
        }
        g2.drawImage(image, screenX, screenY, null);

        // ÁREA DE COLISÃO VISÍVEL
        g2.setColor(Color.RED);
        g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
    }

    public void update() {
        if (keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true || keyH.spacePressed == true) {
            if (keyH.upPressed == true) {
                direction = "up";
            }
            else if (keyH.downPressed == true) {
                direction = "down";
            }
            else if (keyH.leftPressed == true) {
                direction = "left";
            }
            else if (keyH.rightPressed == true) {
                direction = "right";
            }

            collisionOn = false;

            // CHECAR COLISÃO COM O BLOCO
            gp.cChecker.checkTile(this);

            // CHECK OBJECT COLLISION
            int objIndex = gp.cChecker.checkObject(this, true);
            pickUpObject(objIndex);

            // CHECK NPC COLLISION
            int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
            interactNPC(npcIndex);

            // CHECK INTERACTIVE TILE COLLISION
            int iTileIndex = gp.cChecker.checkEntity(this, gp.iTile);
            damageInteractiveTile(iTileIndex);

            // CHECK EVENT
            gp.eHandler.checkEvent();

            // SE A COLISÃO FOR FALSA, O JOGADOR PODE SE MOVER
            if (collisionOn == false && keyH.spacePressed == false) {
                switch (direction) {
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY += speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                }
            }

            gp.keyH.spacePressed = false;

            // TROCADOR DE SPRITES
            spriteCounter++;
            if (spriteCounter > 6) {
                switch (spriteNum) {
                    case 1 -> spriteNum = 2;
                    case 2 -> spriteNum = 3;
                    case 3 -> spriteNum = 4;
                    case 4 -> spriteNum = 5;
                    case 5 -> spriteNum = 6;
                    case 6 -> spriteNum = 7;
                    case 7 -> spriteNum = 1;
                }
                spriteCounter = 0;
            }
        } else {
            standCounter++;

            if (standCounter == 20) {
                spriteNum = 1;
                standCounter = 0;
            }
        }
    }

    public void setItems() {
    }
 
    public int getAttack() {
        return attack = 5;
    }
    
    public int getDefense() {
        return defense = 5;
    }

    public void damageInteractiveTile(int i) {
        if (i != 999 && gp.iTile[gp.currentMap][i].destructible == true && gp.keyH.ePressed) {
            gp.iTile[gp.currentMap][i] = gp.iTile[gp.currentMap][i].getDestroyedForm();
        }
    }

    public void pickUpObject(int i) {
        if (i != 999) {
            // PEGAR ITENS SEM ARMAZENAR
            if (gp.obj[gp.currentMap][i].type == type_pickUpOnly) {
                gp.obj[gp.currentMap][i].use(this);
                gp.obj[gp.currentMap][i] = null;
            }
            // ITENS INVENTÁRIO
            else {
                String text;
                if (inventory.size() != maxInventorySize) {      
                    inventory.add(gp.obj[gp.currentMap][i]);
                    text = "Got a " + gp.obj[gp.currentMap][i].name + "!";
                    gp.obj[gp.currentMap][i] = null;
                } else {
                    text = "You cannot carry any more!";
                }
                gp.ui.addMessage(text);
            }
        }
    }

    public void interactNPC(int i) {
        if (i != 999) {
            if (gp.keyH.spacePressed == true) {
                gp.gameState = gp.dialogueState;
                gp.npc[gp.currentMap][i].speak();
                // gp.ui.addMessage("NPC");
                // gp.ui.addMessage("Exp + " + gp.npc[i].exp);
                // exp += gp.npc[i].exp;
                // checkLevelUp();
            }
        }
    }   

    public void checkLevelUp() {
        if (exp >= nextLevelExp) {
            level++;
            nextLevelExp *= 2;

            gp.gameState = gp.dialogueState;
            gp.ui.currentDialogue =  "You are Level " + level + " now!";
        }
    }

    public void selectItem() {
        int itemIndex = gp.ui.getItemIndexOnSlot(gp.ui.playerSlotCol, gp.ui.playerSlotRow);

        if (itemIndex < inventory.size()) {
            Entity selectedItem = inventory.get(itemIndex);

            // if (selectedItem.type == type_usable) {
            //     selectedItem.use(this);
            //     inventory.remove(itemIndex);
            // } else 
            if (selectedItem.type == type_newspaper) {
                selectedItem.use(this);
            }
        }
    }
}
