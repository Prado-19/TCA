package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Collections;

import jdbc.ConfiguracaoDAO;
import jdbc.PlayerDAO;

public class KeyHandler implements KeyListener {

    GamePanel gp;

    // TECLAS PRESSIONADAS
    public boolean upPressed, downPressed, leftPressed, rightPressed, spacePressed, ePressed, enterPressed, gPressed;

    // INVENTÁRIO
    int selectedSlotIndex = -1;
    int currentSlotIndex;
    public boolean inventoryOn = true;

    // DEBUG
    Boolean showDebugText = false;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        // ESTADO DE INÍCIO
        if (gp.gameState == gp.homeState) {
            homeState(code);
        }
        // ESTADO DE TÍTULO
        else if (gp.gameState == gp.titleState) {
            titleState(code);
        }

        else if (gp.gameState == gp.helpState) {
            helpState(code);
        }
        // ESTADO DE CARREGAR JOGO
        else if (gp.gameState == gp.loadGameState) {
            loadGameState(code);
        }
        else if (gp.gameState == gp.createCharacterState) {
            createCharacterState(code);
        }
        // ESTADO DE JOGO
        else if (gp.gameState == gp.playState) {
            playState(code);
        }
        // ESTADO DE PAUSE
        else if (gp.gameState == gp.pauseState) {
            pauseState(code);
        }
        // ESTADO DE DIÁLOGO
        else if (gp.gameState == gp.dialogueState || gp.gameState == gp.cutsceneState) {
            dialogueState(code);
        }
        // ESTADO DO PERSONAGEM
        else if (gp.gameState == gp.characterInventoryState) {
            characterInventoryState(code);
        }
        // ESTADO DE OPÇÕES
        else if (gp.gameState == gp.optionsState) {
            optionsState(code);
        }
        // ESTADO DE TROCAS
        else if (gp.gameState == gp.tradeState) {
            tradeState(code);
        }
        // ESTADO DE INVESTIGAÇÃO
        else if (gp.gameState == gp.investigationState) {
            investigationState(code);
        }
        // ESTADO DO MAPA
        else if (gp.gameState == gp.mapState) {
            mapState(code);
        }

        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W) {
            upPressed = false;
        }
        if (code == KeyEvent.VK_S) {
            downPressed = false;
        }
        if (code == KeyEvent.VK_A) {
            leftPressed = false;
        }
        if (code == KeyEvent.VK_D) {
            rightPressed = false;
        }
        if (code == KeyEvent.VK_UP) {
            upPressed = false;
        }
        if (code == KeyEvent.VK_DOWN) {
            downPressed = false;
        }
        if (code == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (code == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }
    
    public void homeState(int code) {
        // IR PARA A TELA DE TÍTULO
        if (code == KeyEvent.VK_ENTER) {
            gp.gameState = gp.titleState;
        }
    }

    public void titleState(int code) {
        // CRIAR CONFIGURAÇÃO NO BANCO DE DADOS
        ConfiguracaoDAO configuracaoDAO = new ConfiguracaoDAO();

        // CRIAR PLAYER NO BANCO DE DADOS
        PlayerDAO playerDAO = new PlayerDAO();
        if (playerDAO.registroJaExiste() == false) {
            playerDAO.insert("fulano");
            gp.player.name = playerDAO.getNome();
            gp.player.worldX = playerDAO.getPosicaoX() * gp.tileSize;
            gp.player.worldY = playerDAO.getPosicaoY() * gp.tileSize;
            gp.player.direction = playerDAO.getDirecaoPlayer();
            gp.player.coin = playerDAO.getMoedas();
        }

        // MOVIMENTAÇÃO DAS OPÇÕES
        if (code == KeyEvent.VK_W) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = 3;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_S) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > 3) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_UP) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = 3;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_DOWN) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > 3) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }

        // ESCOLHER OPÇÃO DO JOGO
        if (code == KeyEvent.VK_ENTER) {
            if (gp.ui.commandNum == 0) {
                // CRIAR PLAYER NO BANCO DE DADOS
                playerDAO.update(42, 11, "down", 0);
                gp.player.worldX = playerDAO.getPosicaoX() * gp.tileSize;
                gp.player.worldY = playerDAO.getPosicaoY() * gp.tileSize;
                gp.player.direction = playerDAO.getDirecaoPlayer();
                gp.player.coin = playerDAO.getMoedas();
                playerDAO.list();

                configuracaoDAO.update(4, 4);
                gp.music.volumeScale = configuracaoDAO.getMusic();
                gp.se.volumeScale = configuracaoDAO.getSFX();
                configuracaoDAO.list();

                gp.playSE(5);
                gp.gameState = gp.playState;
                gp.ui.commandNum = 0;
                gp.playMusic(0);

                // // ITEM
                // ItemDAO itemDAO = new ItemDAO();
                // itemDAO.insert("Espada", "Arma");
                // itemDAO.list();
                // // itemDAO.delete(1);
            }
            if (gp.ui.commandNum == 1) {
                // RECUPERA CONFIGURAÇÃO NO BANCO DE DADOS
                gp.music.volumeScale = configuracaoDAO.getMusic();
                gp.se.volumeScale = configuracaoDAO.getSFX();
                configuracaoDAO.list();

                gp.player.worldX = playerDAO.getPosicaoX() * gp.tileSize;
                gp.player.worldY = playerDAO.getPosicaoY() * gp.tileSize;
                gp.player.direction = playerDAO.getDirecaoPlayer();
                gp.player.coin = playerDAO.getMoedas();
                playerDAO.list();

                gp.playSE(5);
                gp.gameState = gp.loadGameState;
                gp.ui.commandNum = 0;
            }
            if (gp.ui.commandNum == 2) {
                gp.playSE(5);
                gp.ui.commandNum = 0;
                gp.gameState = gp.helpState;
            }
            if (gp.ui.commandNum == 3) {
                System.exit(0);
            }
        }
    }

    public void helpState(int code) {
        if (code == KeyEvent.VK_ENTER) {
            enterPressed = true;
        }

        int maxCommandNum = 0;
        switch (gp.ui.subState) {
            case 0:
                maxCommandNum = 2;
                break;
            case 1:
                maxCommandNum = 0;
                break;
            case 2:
                maxCommandNum = 0;
                break;
        }

        if (code == KeyEvent.VK_W) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = maxCommandNum;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_S) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > maxCommandNum) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_UP) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = maxCommandNum;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_DOWN) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > maxCommandNum) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
    }

    public void loadGameState(int code) {
        if (code == KeyEvent.VK_W) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = 2;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_S) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > 2) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_UP) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = 2;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_DOWN) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > 2) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_SPACE) {
            if (gp.ui.commandNum == 0) {
                // RECUPERA CONFIGURAÇÃO NO BANCO DE DADOS
                ConfiguracaoDAO configuracaoDAO = new ConfiguracaoDAO();
                gp.music.volumeScale = configuracaoDAO.getMusic();
                gp.se.volumeScale = configuracaoDAO.getSFX();
                configuracaoDAO.list();
                
                gp.playSE(5);
                gp.gameState = gp.playState;
                gp.ui.commandNum = 0;
                gp.playMusic(0);
            }
            if (gp.ui.commandNum == 1) {
                gp.gameState = gp.titleState;
                gp.ui.commandNum = 0;
            }
        }
    }

    public void createCharacterState(int code) {
        if (code == KeyEvent.VK_W) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = 2;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_S) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > 2) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_UP) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = 2;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_DOWN) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > 2) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        
    }

    public void playState(int code) {
        // MOVIMENTAÇÃO
        if (code == KeyEvent.VK_W) {
            upPressed = true;
        }
        if (code == KeyEvent.VK_S) {
            downPressed = true;
        }
        if (code == KeyEvent.VK_A) {
            leftPressed = true;
        }
        if (code == KeyEvent.VK_D) {
            rightPressed = true;
        }
        // INVENTÁRIO PEQUENO
        if (code == KeyEvent.VK_LEFT) {
            if (gp.ui.playerSlotCol != 0) {
                gp.ui.playerSlotCol--;
            }
        }
        if (code == KeyEvent.VK_RIGHT) {
            if (gp.ui.playerSlotCol != 4) {
                gp.ui.playerSlotCol++;
            }
        }
        currentSlotIndex = gp.ui.getItemIndexOnSlot(gp.ui.playerSlotCol, gp.ui.playerSlotRow);
        if (code == KeyEvent.VK_ENTER && currentSlotIndex < gp.player.inventory.size()) {
            gp.playSE(5);
            if (selectedSlotIndex == -1) {
                selectedSlotIndex = currentSlotIndex;
            } else {
                Collections.swap(gp.player.inventory, selectedSlotIndex, currentSlotIndex);
                selectedSlotIndex = -1;
                enterPressed = false;
            }
        }
        if (currentSlotIndex < gp.player.inventory.size()) {
            entity.Entity selectedItem = gp.player.inventory.get(currentSlotIndex);
            if (code == KeyEvent.VK_G && selectedItem.type == selectedItem.type_newspaper) {
                 gp.ui.currentNewspaper = 0;
                gp.gameState = gp.investigationState;
            }
        }
        // PAUSAR
        if (code == KeyEvent.VK_P) {
            gp.stopMusic();
            gp.gameState = gp.pauseState;
        }
        // STATUS DO PLAYER / INVETÁRIO
        if (code == KeyEvent.VK_C) {
            if (inventoryOn == true) {
                inventoryOn = false;
            }
            gp.stopMusic();
            gp.gameState = gp.characterInventoryState;
            gp.ui.playerSlotCol = 0;
            gp.ui.playerSlotRow = 0;
        }
        // INTERAÇÃO COM OS NPC
        if (code == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
        // CONFIRMAR
        if (code == KeyEvent.VK_ENTER) {
            enterPressed = true;
        }
        // INTERÇÃO COM OS BLOCOS
        if (code == KeyEvent.VK_E) {
            ePressed = true;
        }
        // CONFIGURAÇÕES
        if (code == KeyEvent.VK_ESCAPE) {
            gp.gameState = gp.optionsState;
        }
        // MAPA
        if (code == KeyEvent.VK_M) {
            gp.gameState = gp.mapState;
        }
        // DEBUG
        if (code == KeyEvent.VK_T) {
            if (showDebugText == false) {
                showDebugText = true;
            } else if (showDebugText == true) {
                showDebugText = false;
            }
        }
        // CARREGAR MAPA
        if (code == KeyEvent.VK_R) {
            switch (gp.currentMap) {
                case 0:
                    gp.tileM.loadMap("/res/maps/world-mundi.txt", 0);
                    break;
                case 1:
                    gp.tileM.loadMap("/res/maps/world-1.txt", 1);
                    break;
            }
        }
    }

    public void mapState(int code) {
        if (code == KeyEvent.VK_M) {
            gp.gameState = gp.playState;
        }
    }

    public void tradeState(int code) {
        if (code == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
        
        if (gp.ui.subState == 0) {
            if (code == KeyEvent.VK_W) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) {
                    gp.ui.commandNum = 2;
                }
                gp.playSE(5);
            }
            if (code == KeyEvent.VK_S) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 2) {
                    gp.ui.commandNum = 0;
                }
                gp.playSE(5);
            }
                if (code == KeyEvent.VK_UP) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) {
                    gp.ui.commandNum = 2;
                }
                gp.playSE(5);
            }
            if (code == KeyEvent.VK_DOWN) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 2) {
                    gp.ui.commandNum = 0;
                }
                gp.playSE(5);
            }
        }

        if (gp.ui.subState == 1) {
            npcInventory(code);
            if (code == KeyEvent.VK_ESCAPE) {
                gp.ui.subState = 0;
            }
        }
        if (gp.ui.subState == 2) {
            playerInventory(code);
            if (code == KeyEvent.VK_ESCAPE) {
                gp.ui.subState = 0;
            }
        }
    }

    public void pauseState(int code) {
        if (code == KeyEvent.VK_P) {
            gp.playMusic(code);
            gp.gameState = gp.playState;
        }
    }

    public void investigationState(int code) {
        if (code == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
        if (spacePressed == true) {
            spacePressed = false;
            gp.ui.currentNewspaper++;
            if (gp.ui.currentNewspaper < 1) {
                gp.ui.currentNewspaper++;
            }
            if (gp.ui.currentNewspaper > 1) {
                gp.ui.currentNewspaper = -1;
                gp.gameState = gp.playState;
            }
        }
    }

    public void dialogueState(int code) {
        if (code == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
    }

    public void characterInventoryState(int code) {
        if (code == KeyEvent.VK_C) {
            gp.playMusic(code);
            gp.gameState = gp.playState;
            gp.ui.playerSlotCol = 0;
            gp.ui.playerSlotRow = 0;
        }
        playerInventory(code);
        currentSlotIndex = gp.ui.getItemIndexOnSlot(gp.ui.playerSlotCol, gp.ui.playerSlotRow);
        if (code == KeyEvent.VK_ENTER && currentSlotIndex < gp.player.inventory.size()) {
            gp.playSE(5);
            if (selectedSlotIndex == -1) {
                selectedSlotIndex = currentSlotIndex;
            } else {
                Collections.swap(gp.player.inventory, selectedSlotIndex, currentSlotIndex);
                selectedSlotIndex = -1;
                enterPressed = false;
            }
        }
        if (code == KeyEvent.VK_G) {
            gp.player.selectItem();
        }
    }

    public void playerInventory(int code) {
        if (code == KeyEvent.VK_W) {
            if (gp.ui.playerSlotRow != 0) {
                gp.ui.playerSlotRow--;
            }
        }
        if (code == KeyEvent.VK_S) {
            if (gp.ui.playerSlotRow != 4) {
                gp.ui.playerSlotRow++;
            }
        }
        if (code == KeyEvent.VK_A) {
            if (gp.ui.playerSlotCol != 0) {
                gp.ui.playerSlotCol--;
            }
        }
        if (code == KeyEvent.VK_D) {
            if (gp.ui.playerSlotCol != 4) {
                gp.ui.playerSlotCol++;
            }
        }
        if (code == KeyEvent.VK_UP) {
            if (gp.ui.playerSlotRow != 0) {
                gp.ui.playerSlotRow--;
            }
        }
        if (code == KeyEvent.VK_DOWN) {
            if (gp.ui.playerSlotRow != 4) {
                gp.ui.playerSlotRow++;
            }
        }
        if (code == KeyEvent.VK_LEFT) {
            if (gp.ui.playerSlotCol != 0) {
                gp.ui.playerSlotCol--;
            }
        }
        if (code == KeyEvent.VK_RIGHT) {
            if (gp.ui.playerSlotCol != 4) {
                gp.ui.playerSlotCol++;
            }
        }
        if (code == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
    }

    public void npcInventory(int code) {
        if (code == KeyEvent.VK_W) {
            if (gp.ui.npcSlotRow != 0) {
                gp.ui.npcSlotRow--;
            }
        }
        if (code == KeyEvent.VK_S) {
            if (gp.ui.npcSlotRow != 4) {
                gp.ui.npcSlotRow++;
            }
        }
        if (code == KeyEvent.VK_A) {
            if (gp.ui.npcSlotCol != 0) {
                gp.ui.npcSlotCol--;
            }
        }
        if (code == KeyEvent.VK_D) {
            if (gp.ui.npcSlotCol != 4) {
                gp.ui.npcSlotCol++;
            }
        }
        if (code == KeyEvent.VK_UP) {
            if (gp.ui.npcSlotRow != 0) {
                gp.ui.npcSlotRow--;
            }
        }
        if (code == KeyEvent.VK_DOWN) {
            if (gp.ui.npcSlotRow != 4) {
                gp.ui.npcSlotRow++;
            }
        }
        if (code == KeyEvent.VK_LEFT) {
            if (gp.ui.npcSlotCol != 0) {
                gp.ui.npcSlotCol--;
            }
        }
        if (code == KeyEvent.VK_RIGHT) {
            if (gp.ui.npcSlotCol != 4) {
                gp.ui.npcSlotCol++;
            }
        }
    }

    public void optionsState(int code) {
        if (code == KeyEvent.VK_ESCAPE) {
            gp.gameState = gp.playState;
            gp.ui.commandNum = 0;
        }

        if (code == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }

        int maxCommandNum = 0;
        switch (gp.ui.subState) {
            case 0:
                maxCommandNum = 3;
                break;
            case 2:
                maxCommandNum = 1;
                break;
        }

        if (code == KeyEvent.VK_W) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = maxCommandNum;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_S) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > maxCommandNum) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_UP) {
            gp.ui.commandNum--;
            if (gp.ui.commandNum < 0) {
                gp.ui.commandNum = maxCommandNum;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_DOWN) {
            gp.ui.commandNum++;
            if (gp.ui.commandNum > maxCommandNum) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(5);
        }
        if (code == KeyEvent.VK_A) {
            if (gp.ui.subState == 0) {
                if (gp.ui.commandNum == 0 && gp.music.volumeScale > 0) {
                    gp.music.volumeScale--;
                    gp.music.checkVolume();
                }
                if (gp.ui.commandNum == 1 && gp.se.volumeScale > 0) {
                        gp.se.volumeScale--;
                        gp.se.checkVolume();
                }
            }
        }
        if (code == KeyEvent.VK_D) {
            if (gp.ui.subState == 0) {
                if (gp.ui.commandNum == 0 && gp.music.volumeScale < 5) {
                    gp.music.volumeScale++;
                    gp.music.checkVolume();
                    
                }
                if (gp.ui.commandNum == 1 && gp.se.volumeScale < 5) {
                    gp.se.volumeScale++;
                    gp.se.checkVolume();
                }
            }
        }
        if (code == KeyEvent.VK_LEFT) {
            if (gp.ui.subState == 0) {
                if (gp.ui.commandNum == 0 && gp.music.volumeScale > 0) {
                    gp.music.volumeScale--;
                    gp.music.checkVolume();
                }
                if (gp.ui.commandNum == 1 && gp.se.volumeScale > 0) {
                    gp.se.volumeScale--;
                    gp.se.checkVolume();
                }
            }
        }
        if (code == KeyEvent.VK_RIGHT) {
            if (gp.ui.subState == 0) {
                if (gp.ui.commandNum == 0 && gp.music.volumeScale < 5) {
                    gp.music.volumeScale++;
                    gp.music.checkVolume();
                }
                if (gp.ui.commandNum == 1 && gp.se.volumeScale < 5) {
                    gp.se.volumeScale++;
                    gp.se.checkVolume();
                }
            }
        }
        if (gp.ui.subState == 2) {
            ConfiguracaoDAO configuracaoDAO = new ConfiguracaoDAO();
            configuracaoDAO.update(gp.music.volumeScale, gp.se.volumeScale);
            configuracaoDAO.list();

            PlayerDAO playerDAO = new PlayerDAO();
            playerDAO.update((gp.player.worldX + gp.player.solidArea.x) / gp.tileSize, (gp.player.worldY + gp.player.solidArea.y) / gp.tileSize, gp.player.direction, gp.player.coin);
            playerDAO.list();
        }
    }
}
