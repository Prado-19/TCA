package main;

import entity.Entity;

public class EventHandler{

    GamePanel gp;
    Entity eventMaster;
    EventRect eventRect[][][];
    int previousEventX, previousEventY;
    boolean canTouchEvent = true;
    int tempMap, tempCol, tempRow;

    public EventHandler(GamePanel gp) {
        this.gp = gp;

        eventMaster = new Entity(gp);

        eventRect = new EventRect[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

        int map = 0;
        int col = 0;
        int row = 0;
        while (map < gp.maxMap && col < gp.maxWorldCol && row < gp.maxWorldRow) {
            eventRect[map][col][row] = new EventRect();
            eventRect[map][col][row].x = 23;
            eventRect[map][col][row].y = 23;
            eventRect[map][col][row].width = 2;
            eventRect[map][col][row].height = 2;
            eventRect[map][col][row].eventRectDefaultX = eventRect[map][col][row].x;
            eventRect[map][col][row].eventRectDefaultY = eventRect[map][col][row].y;

            col++;
            if (col == gp.maxWorldCol) {
                col = 0;
                row++;

                if (row == gp.maxWorldRow) {
                    row = 0;
                    map++;
                }
            }
        }
        setDialogue();
    }

    public void setDialogue() {
        // DIÁLOGOS DAS CASAS NÃO FINALIZADAS
        eventMaster.dialogues[0][0] = "Os desenvolvedores não trabalharam\npara finalizar o jogo por isso não deu\npara terminar!";

        // DIÁLOGOS DA CASA 1
        eventMaster.dialogues[1][0] = "É melhor eu não mexer nessa geladei-\nra, opa espera tem alguma coisa presa\naqui. ▼";
        eventMaster.dialogues[1][1] = "Tem um bilhete preso na geladeira!";

        eventMaster.dialogues[2][0] = "Tem um bolo assando nesse fogão!";

        eventMaster.dialogues[3][0] = "Esse ármario está trancado.";

        eventMaster.dialogues[4][0] = "Parece que essa pia está entupida é\nmelhor encontrar um desentupidor.";
    }

    public void checkEvent() {
        int itemIndex = gp.ui.getItemIndexOnSlot(gp.ui.playerSlotCol, gp.ui.playerSlotRow);
        boolean magnifyingGlassOn = false;
        
        if (itemIndex < gp.player.inventory.size()) {
            Entity selectedItem = gp.player.inventory.get(itemIndex);

            if (selectedItem.type == gp.player.type_MagnifyingGlass) {
                magnifyingGlassOn = true;
            }
        }

        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);
        if (distance > gp.tileSize) {
            canTouchEvent = true;
        }

        if (canTouchEvent == true) {
            // CASA 1
            if (hit(0, 36, 19, "up") == true) {
                teleport(1, 50, 53);
            }
            else if (hit(1, 50, 53, "any") == true) {
                teleport(0, 36, 19);
            }
            else if (gp.keyH.iPressed == true && magnifyingGlassOn == true) {
                if (hit(1, 55, 48, "any") == true) {
                    mensage(1);
                }
                else if (hit(1, 54, 48, "any") == true) {
                    mensage(2);
                }
                else if (hit(1, 53, 48, "any") == true) {
                    mensage(3);
                }
                else if (hit(1, 52, 48, "any") == true) {
                    mensage(4);
                }
            }


            // CASA 2
            else if (hit(0, 49,18, "up") == true) {
                teleport(1, 3, 8);
            }
            else if (hit(1, 2, 8, "any") == true || hit(1, 3, 8, "any") == true || hit(1, 4, 8, "any") == true) {
                teleport(0, 49,18);
            }

            // CASA 3
            else if (hit(0, 54, 16, "up") == true) {
                teleport(1, 3, 8);
            }
            else if (hit(1, 2, 8, "any") == true || hit(1, 3, 8, "any") == true || hit(1, 4, 8, "any") == true) {
                teleport(0, 54, 16);
            }

            // CASA 4
            else if (hit(0, 56,21, "up") == true) {
                teleport(1, 3, 8);
            }
            else if (hit(1, 2, 8, "any") == true || hit(1, 3, 8, "any") == true || hit(1, 4, 8, "any") == true) {
                teleport(0, 56, 21);
            }

            // CASA 5
            else if (hit(0, 48,25, "up") == true) {
                teleport(1, 3, 8);
            }
            else if (hit(1, 2, 8, "any") == true || hit(1, 3, 8, "any") == true || hit(1, 4, 8, "any") == true) {
                teleport(0, 48,25);
            }

            // CASA 6
            else if (hit(0, 28,27, "up") == true) {
                teleport(1, 3, 8);
            }
            else if (hit(1, 2, 8, "any") == true || hit(1, 3, 8, "any") == true || hit(1, 4, 8, "any") == true) {
                teleport(0, 28,27);
            }

            // CASA 7
            else if (hit(0, 18,25, "up") == true) {
                teleport(1, 3, 8);
            }
            else if (hit(1, 2, 8, "any") == true || hit(1, 3, 8, "any") == true || hit(1, 4, 8, "any") == true) {
                teleport(0, 18,25);
            }

            // CASA 8
            else if (hit(0, 27, 34, "up") == true) {
                teleport(1, 3, 8);
            }
            else if (hit(1, 2, 8, "any") == true || hit(1, 3, 8, "any") == true || hit(1, 4, 8, "any") == true) {
                teleport(0, 27, 24);
            }

            // CASAS AINDA NÃO FINALIZADAS
            else if (hit(0, 43, 84, "up") == true || hit(0, 34, 75, "up") == true || hit(0, 27, 72, "up") == true || hit(0, 38, 68, "up") == true || hit(0, 47, 65, "up") == true || hit(0, 28, 63, "up") == true || hit(0, 34, 56, "up") == true || hit(0, 42, 55, "up") == true || hit(0, 51, 57, "up") == true || hit(0, 57, 60, "up") == true || hit(0, 66, 61, "up") == true || hit(0, 77, 77, "up") == true || hit(0, 67, 74, "up") == true || hit(0, 73, 68, "up") == true || hit(0, 82, 63, "up") == true || hit(0, 76, 60, "up") == true || hit(0, 69, 54, "up") == true || hit(0, 84, 53, "up") == true || hit(0, 79, 47, "up") == true || hit(0, 71, 48, "up") == true || hit(0, 61, 53, "up") == true || hit(0, 24, 53, "up") == true || hit(0, 18, 48, "up") == true || hit(0, 30, 47, "up") == true || hit(0, 23, 40, "up") == true || hit(0, 33, 39, "up") == true || hit(0, 40, 43, "up") == true || hit(0, 48, 43, "up") == true || hit(0, 45, 38, "up") == true || hit(0, 60, 43, "up") == true || hit(0, 74, 39, "up") == true || hit(0, 83, 37, "up") == true || hit(0, 67, 34, "up") == true) {
                lockedDoor();
            }

            // else if (hit(0, 10, 10, "any") == true) {
            //     cutscene();
            // }
            // else if (hit(1, 6, 8, "any") == true) {
            //     openInvestigationScreen(gp.investigationState);
            // }
            // else if (hit(1, 10, 2, "any") == true) {
            //     teleport(2, 1, 1);
            // }
        }
    }

    public boolean hit(int map, int col, int row, String reqDirection) {
        boolean hit = false;

        if (map == gp.currentMap) {
            gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
            gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
            eventRect[map][col][row].x = col * gp.tileSize + eventRect[map][col][row].x;
            eventRect[map][col][row].y = row * gp.tileSize + eventRect[map][col][row].y;

            if (gp.player.solidArea.intersects(eventRect[map][col][row]) && eventRect[map][col][row].eventDone == false) {
                if (gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
                    hit = true;

                    previousEventX = gp.player.worldX;
                    previousEventY = gp.player.worldY;
                }
            }
            gp.player.solidArea.x = gp.player.solidAreaDefaultX;
            gp.player.solidArea.y = gp.player.solidAreaDefaultY;
            eventRect[map][col][row].x = eventRect[map][col][row].eventRectDefaultX;
            eventRect[map][col][row].y = eventRect[map][col][row].eventRectDefaultY;
        }
        return hit;
    }

    public void teleport(int map, int col, int row) {
        gp.gameState = gp.transitionState;
        tempMap = map;
        tempCol = col;
        tempRow = row;
        canTouchEvent = false;
    }

    public void openInvestigationScreen(int gameState) {
        gp.ui.currentNewspaper = 0;
        eventMaster.startDialogue(eventMaster, 0);
        gp.gameState = gp.investigationState;
        canTouchEvent = false;
    }

    public void lockedDoor() {
        eventMaster.startDialogue(eventMaster, 0);
        canTouchEvent = false;
    }

    public void mensage(int numMessage) {
        eventMaster.startDialogue(eventMaster, numMessage);
        gp.keyH.iPressed = false;
        canTouchEvent = false;
        if (numMessage == 1) {
            readPapers();
        }
    }

    public void readPapers() {
        gp.ui.currentPapers = 0;
        gp.gameState = gp.readPapersState;
        canTouchEvent = false;
    }

    // public void cutscene() {
    //     gp.gameState = gp.cutsceneState;
    //     gp.csManager.sceneNum = gp.csManager.outro;
    // }
}
