package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import entity.Entity;

public class UI {

    GamePanel gp;
    Graphics2D g2;

    // OUTROS
    public BufferedImage screenTiTle, image, arrow, screenCreateCharacter;
    public Entity npc;

    {
        try {
            screenTiTle = ImageIO.read(getClass().getResourceAsStream("/res/title-screen/screen-title.png"));
            screenCreateCharacter = ImageIO.read(getClass().getResourceAsStream("/res/title-screen/screen-create-character.png"));
            arrow = ImageIO.read(getClass().getResourceAsStream("/res/icon/arrow-white.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // TEXTOS
    Font C059_20, C059_30, C059_40, C059_PLAIN_40, C059_60, C059_70, C059_80;
    Color sombra, outra, c1, c2, c3, c4, c5;
    ArrayList<String> message = new ArrayList<>();
    public String currentDialogue = "";
    public boolean messageOn = false;
    int charIndex = 0;
    String combinedText = "";

    // INVENTÁRIOS
    public int playerSlotCol = 0;
    public int playerSlotRow = 0;
    public int npcSlotCol = 0;
    public int npcSlotRow = 0;

    // CONTADORES
    ArrayList<Integer> messageCounter = new ArrayList<>();
    int subState = 0;
    public int currentNewspaper = 0;
    public int currentPapers = 0;
    public int commandNum = 0;
    int counterTransparency = 0;
    int counterTransition = 0;
    int counter;

    public UI(GamePanel gp) {
        this.gp = gp;

        C059_80 = new Font("C059", Font.BOLD, 80);
        C059_70 = new Font("C059", Font.BOLD, 70);
        C059_60 = new Font("C059", Font.BOLD, 60);
        C059_PLAIN_40 = new Font("C059", Font.PLAIN, 40);
        C059_40 = new Font("C059", Font.BOLD, 40);
        C059_30 = new Font("C059", Font.BOLD, 30);
        C059_20 = new Font("C059", Font.BOLD, 20);
        sombra = new Color(45, 45, 45);
        outra = new Color(30, 30, 30);
        c1 = new Color(91, 31, 0);
        c2 = new Color(180, 118, 79);
        c3 = new Color(230,182,139);
        c4 = new Color(240, 190, 90);
        c5 = new Color(0, 0, 0, 210);
    }

    public void draw(Graphics2D g2) {
        this.g2 = g2;

        // ESTADO DE INICÍO
        if (gp.gameState == gp.homeState) {
            drawHomeScreen();
        }
        // ESTADO DE TÍTULO
        if (gp.gameState == gp.titleState) {
            drawTitleScreen();
        }
        // ESTADO DE AJUDA
        if (gp.gameState == gp.helpState) {
            drawHelpScreen();
        }

        
        if (gp.gameState == gp.createCharacterState) {
            drawCreateCharacterScreen();
        }


        // ESTADO DE JOGO
        if (gp.gameState == gp.playState) {
            drawMessage();
            drawInventorySmall();
        }

        if (gp.gameState == gp.readPapersState) {
            drawReadPapersScreen();
        }

        
        if (gp.gameState == gp.loadGameState) {
            drawLoadGameScreen();
        }

        
        
        // ESTADO DE PAUSE
        if (gp.gameState == gp.pauseState) {
            drawPauseScreen();
        }
        // ESTADO DE DIÁLOGO
        if (gp.gameState == gp.dialogueState) {
            drawDialogueScreen(npc);
        }
        // ESTADO DO PERSONAGEM
        if (gp.gameState == gp.characterInventoryState) {
            drawCharacterScreen();
            drawInventory(gp.player, true);
        }
        // ESTADO DE OPÇÕES
        if (gp.gameState == gp.optionsState) {
            drawOptionsScreen();
        }
        // ESTADO DE TRANSIÇÃO
        if (gp.gameState == gp.transitionState) {
            drawTransition();
        }
        // ESTADO DE TROCAS
        if (gp.gameState == gp.tradeState) {
            drawTradeScreen();
        }
        // ESTADO DE INVESTIGAÇÃO
        if (gp.gameState == gp.investigationState) {
            drawInvestigationsScreen();
        }
    }

    public void drawHomeScreen() {
        // DESENHAR QUADRO
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        // IMAGEM TELA FUNDO
        g2.drawImage(screenTiTle, 0, 0, gp.screenWidth, gp.screenHeight, null);

        // TÍTULO
        g2.setFont(C059_80);
        String text = "BOSTON MYSTERY";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 6;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); 

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        // TEXTOS
        g2.setFont(C059_20);
        text = "PRESSIONE ENTER PARA INICIAR";
        x = getXforCenteredText(text);
        y += gp.tileSize * 3;

        g2.setColor(new Color(45, 45, 45, counterTransparency * 5));
        g2.drawString(text, x + 3, y + 3);

        g2.setColor(new Color(255, 255, 255, counterTransparency * 5));
        g2.drawString(text, x, y);

        text = "FEITO POR: ISABELI & LEANDRO - 2026";
        x = getXforCenteredText(text);
        y += gp.tileSize * 5 + gp.tileSize / 2;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        // CONTADOR DE TRANSPARENCIA
        counterTransparency++;
        if (counterTransparency == 50) {
            counterTransparency = 0;
        }
    }

    public void drawTitleScreen() {
        // DESENHAR QUADRO
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        
        // IMAGEM TELA FUNDO
        g2.drawImage(screenTiTle, 0, 0, gp.screenWidth, gp.screenHeight, null);

        // TÍTULO
        g2.setFont(C059_80);
        String text = "BOSTON MYSTERY";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 6;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        // MENU
        g2.setFont(C059_40);
        text = "NOVO JOGO";
        x = getXforCenteredText(text);
        y += gp.tileSize * 3;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        if (commandNum == 0) {
            g2.drawImage(arrow, x - 40, y - 30, gp.tileSize / 2, gp.tileSize / 2, null);
        }

        text = "CARREGAR JOGO";
        x = getXforCenteredText(text);
        y += gp.tileSize;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        if (commandNum == 1) {
            g2.drawImage(arrow, x - 40, y - 30, gp.tileSize / 2, gp.tileSize / 2, null);
        }

        text = "OPÇÕES";
        x = getXforCenteredText(text);
        y += gp.tileSize;
        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        if (commandNum == 2) {
            g2.drawImage(arrow, x - 40, y - 30, gp.tileSize / 2, gp.tileSize / 2, null);
        }

        text = "SAIR";
        x = getXforCenteredText(text);
        y += gp.tileSize;
        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        if (commandNum == 3) {
            g2.drawImage(arrow, x - 40, y - 30, gp.tileSize / 2, gp.tileSize / 2, null);
        }
    }

    public void drawHelpScreen() {
        // DESENHAR QUADRO
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        // IMAGEM TELA FUNDO
        g2.drawImage(screenTiTle, 0, 0, gp.screenWidth, gp.screenHeight, null);


        switch (subState) {
            case 0 -> optionsGame();
            case 1 -> optionsControls();
            case 2 -> howToPlay();
        }
        gp.keyH.enterPressed = false;
    }


    public void drawReadPapersScreen() {
        switch (currentPapers) {
            case 0:
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/papers/paper-1.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                g2.drawImage(image, gp.tileSize * 3, gp.tileSize * 2, gp.tileSize * 14, gp.tileSize * 11, null);
                break;
        }
    }

    public void optionsGame() {
        // DESENHAR TELA
        int frameX = gp.tileSize * 4;
        int frameY = gp.tileSize * 4;
        int frameWidth = gp.tileSize * 12;
        int frameHeight = gp.tileSize * 7;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        int textX;
        int textY;

        // TÍTULO
        g2.setFont(C059_60);
        String text = "OPÇÕES";
        textX = getXforCenteredText(text);
        textY = frameY + (gp.tileSize + (gp.tileSize / 2));
        g2.drawString(text, textX, textY);

        // MENU
        g2.setFont(C059_30);
        text = "CONTROLES";
        textX = frameX + gp.tileSize;
        textY += gp.tileSize * 2;
        g2.drawString(text, textX, textY);

        if (commandNum == 0) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.enterPressed == true) {
                subState = 1;
                commandNum = 0;
            }
        }

        text = "COMO JOGAR";
        textY += gp.tileSize;
        g2.drawString(text, textX, textY);

        if (commandNum == 1) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.enterPressed == true) {
                subState = 2;
                commandNum = 0;
            }
        }

        // VOLTAR
        text = "VOLTAR";
        textY += gp.tileSize;
        g2.drawString(text, textX, textY);

        if (commandNum == 2) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.enterPressed == true) {
                subState = 0;
                commandNum = 2;
                gp.gameState = gp.titleState;
            }
        }
    }

    public void optionsControls() {
        // DESENHAR TELA
        int frameX = gp.tileSize * 4;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize * 12;
        int frameHeight = gp.tileSize * 13;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        int textX;
        int textY;

        // TÍTULO
        g2.setFont(C059_60);
        String text = "CONTROLES";
        textX = getXforCenteredText(text);
        textY = frameY + (gp.tileSize + (gp.tileSize / 2));
        g2.drawString(text, textX, textY);

        // CONTROLES
        g2.setFont(C059_20);
        textX = frameX + gp.tileSize;
        textY += gp.tileSize * 2;
        g2.drawString("MOVIMENTAÇÃO", textX, textY);
        textY += gp.tileSize;
        g2.drawString("INVENTÁRIO & STATUS DO JOGADOR", textX, textY);
        textY += gp.tileSize;
        g2.drawString("MOVIMENTAÇÃO INVENTÁRIO", textX, textY);
        textY += gp.tileSize;
        g2.drawString("CONFIRMAR", textX, textY);
        textY += gp.tileSize;
        g2.drawString("OPÇÕES", textX, textY);

        textX = frameX + gp.tileSize * 10;
        textY = frameY + gp.tileSize * 3 + gp.tileSize / 2;
        g2.drawString("WASD", textX, textY);
        textY += gp.tileSize;
        g2.drawString("C", textX, textY);
        textY += gp.tileSize;
        g2.drawString("↑ ← ↓ →", textX, textY);
        textY += gp.tileSize;
        g2.drawString("ENTER", textX, textY);
        textY += gp.tileSize;
        g2.drawString("ESC", textX, textY);

        // VOLTAR
        textX = frameX + gp.tileSize;
        textY = frameY + (gp.tileSize * 11);
        g2.drawString("VOLTAR", textX, textY);
        if (commandNum == 0) {
            g2.drawImage(arrow, textX - 40, textY - 31, 40, 40, null);
            if (gp.keyH.enterPressed == true) {
                subState = 0;
                commandNum = 0;
            }
        }
    }

    public void howToPlay() {
        // DESENHAR TELA
        int frameX = gp.tileSize * 4;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize * 12;
        int frameHeight = gp.tileSize * 13;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        int textX;
        int textY;

        // TÍTULO
        g2.setFont(C059_60);
        String text = "COMO JOGAR";
        textX = getXforCenteredText(text);
        textY = gp.tileSize * 2 + gp.tileSize / 3;
        g2.drawString(text, textX, textY);

        // TEXTO
        g2.setFont(C059_20);
        textY += gp.tileSize;
        text = "O jogo se passa em uma cidade no campo no ano de 1984, onde\nvocê é o detetive e terá que encontrar e prender um assassino\nem série, para que isso aconteça você terá que passar por enigmas\nque te levarão até no assassino, é importante lembrar que um enigma\ndesbloqueia o outro epor isso você deve seguir a ordem do jogo.\nHaverá pelo mapa alguns NPCs que você poderá interagir e\ncomprar os itens que precisar para resolver os enigmas, além\nde comprar você também poderá vender os itens do seu\ninventário se necessário até porque seu inventário só comporta\naté 25 itens. Nem todos os NPCs vendem e compram itens,\nalguns irão conversar com você e te direcionar onde você\nprecisará ir, então também é muito importante que você interaja\ncom os NPCs para não ficar perdido. Terá também algumas\nmensagens, cartas, recados espalhadas pelo mapa, também é\nimportante que você as leia para conseguir dar segmento em seu\njogo e entender o que precisará fazer. Se você ficar confuso\nou em dúvida de para que serve algum item, você pode entrar\nem seu inventário e a descrição de cada item aparecerá lá,\nbasta você selecioná-lo.";

        for(String line : text.split("\n")) {
            textX = getXforCenteredText(line);
            g2.drawString(line, textX, textY);
            textY += gp.tileSize / 2;
        }

        // VOLTAR
        g2.setFont(C059_30);
        text = "VOLTAR";
        textX = frameX + gp.tileSize;
        textY += gp.tileSize / 2;
        g2.drawString(text, textX, textY);
        if (commandNum == 0) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.enterPressed == true) {
                subState = 0;
                commandNum = 1;
            }
        }
    }

    public void drawLoadGameScreen() {
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        // IMAGEM TELA
        try {
            screenTiTle = ImageIO.read(getClass().getResourceAsStream("/res/title-screen/screen-title.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        g2.drawImage(screenTiTle, 0, 0, gp.screenWidth, gp.screenHeight, null);

        // TÍTULO
        g2.setFont(C059_80);
        String text = "WORLD MYSTERY";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 6;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sombra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto

        // IMAGEM SETA
        try {
            arrow = ImageIO.read(getClass().getResourceAsStream("/res/icon/arrow-white.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // MENU
        g2.setFont(C059_40);
        text = "JOGO 1";
        x = getXforCenteredText(text);
        y += gp.tileSize * 3;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sombra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto
        if (commandNum == 0) {
            g2.drawImage(arrow, x - 40, y - 30, gp.tileSize / 2, gp.tileSize / 2, null);
        }

        text = "VOLTAR";
        x = getXforCenteredText(text);
        y += gp.tileSize;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sombra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto
        if (commandNum == 1) {
            g2.drawImage(arrow, x - 40, y - 30, gp.tileSize / 2, gp.tileSize / 2, null);
        }
    }

    public void drawCreateCharacterScreen() {
        // DESENHAR QUADRO
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        // IMAGEM TELA FUNDO
        g2.drawImage(screenTiTle, 0, 0, gp.screenWidth, gp.screenHeight, null);

        // DESENHAR TELA
        int frameX = gp.tileSize * 2;
        int frameY = gp.tileSize * 2;
        int frameWidth = gp.tileSize * 16;
        int frameHeight = gp.tileSize * 11;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // TÍTULO
        g2.setFont(C059_70);
        String text = "CRIAR PERSONAGEM";
        int x = getXforCenteredText(text);
        int y = frameY + gp.tileSize + gp.tileSize / 2;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sombra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto

        // MENU
        g2.setFont(C059_40);
        text = "NOME:";
        x = frameX + gp.tileSize;
        y += gp.tileSize * 2;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sombra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto

        if (!gp.campoNomeUI.isVisible()) {
            gp.campoNomeUI.setVisible(true);
            gp.campoNomeUI.requestFocusInWindow();
        }
        
        text = "SEXO:";
        y += gp.tileSize * 2;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sombra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto

        if (!gp.campoGeneroHomemUI.isVisible()) {
            gp.campoGeneroHomemUI.setVisible(true);
        }

        if (!gp.campoGeneroMulherUI.isVisible()) {
            gp.campoGeneroMulherUI.setVisible(true);
        }

        text = "PELE:";
        y += gp.tileSize * 2;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sombra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto

        if (!gp.campoCorUI.isVisible()) {
            gp.campoCorUI.setVisible(true);
        }

        if (!gp.botaoConfirmar.isVisible()) {
            gp.botaoConfirmar.setVisible(true);
        }

        // DESENHAR PERSONAGEM
        frameX = gp.tileSize * 12;
        frameY = gp.tileSize * 5;
        frameWidth = gp.tileSize * 5;
        frameHeight = gp.tileSize * 5;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);
    }

    public void drawMessage() {
        int messageX = gp.tileSize;
        int messageY = gp.tileSize * 4;

        g2.setFont(C059_40);

        for (int i = 0; i < message.size(); i++) {
            if (message.get(i) != null) {
                for (String line : message.get(i).split("\n")) {
                    g2.setColor(sombra); // sombra
                    g2.drawString(line, messageX + 3, messageY + 3);
                    g2.setColor(Color.WHITE); // texto
                    g2.drawString(line, messageX, messageY);
                    counter = messageCounter.get(i) + 1;
                    messageCounter.set(i, counter);
                    messageY += gp.tileSize;
                }
                if (messageCounter.get(i) > 210) {
                    message.remove(i);
                    messageCounter.remove(i);
                }
            }
        }
    }

    public void drawInventorySmall() {
        // QUADRO
        int frameX = gp.screenWidth / 2 - gp.tileSize * 3;
        int frameY = gp.screenHeight - (gp.tileSize * 2);
        int frameWidth = gp.tileSize * 6 - (gp.tileSize / 2);
        int frameHeight = gp.tileSize + (gp.tileSize / 2);

        // SLOT 
        final int slotXstart = frameX + 18;
        final int slotYStart = frameY + 18;
        int slotX = slotXstart;
        int slotY = slotYStart;

        drawSubWindowInventorySmall(frameX, frameY, frameWidth, frameHeight, slotX, slotY);

        slotX = slotXstart;
        slotY = slotYStart;

        // DESENHAR ITENS JOGADOR
        for (int i = 0; i < gp.player.inventory.size(); i++) {
            if (i == gp.keyH.selectedSlotIndex && i < 5) {
                g2.setColor(c4);
                g2.fillRoundRect(slotX, slotY, gp.tileSize - 5, gp.tileSize - 5, 20, 20);
            }
            if (i < 5) {
                g2.drawImage(gp.player.inventory.get(i).down1, slotX + 3, slotY + 2, gp.tileSize - 10, gp.tileSize - 10, null);
            }
            

            slotX += gp.tileSize;
        }

        // CURSOR
        int cursorX = slotXstart + (gp.tileSize * playerSlotCol);
        int cursorY = slotYStart + (gp.tileSize * playerSlotRow);
        int cursorWidth = gp.tileSize;
        int cursorHeight = gp.tileSize;

        // DESENHAR CURSOR
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(cursorX, cursorY, cursorWidth - 5, cursorHeight - 5, 20, 20);
    }

    public void drawPauseScreen() {
        g2.setFont(C059_80);
        String text = "PAUSADO";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 2;

        g2.setColor(sombra);
        g2.drawString(text, x + 3, y + 3); // sobra

        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y); // texto
    }

    public void drawDialogueScreen(Entity entity) {
        // JANELA DE DIALOGO
        int x = gp.tileSize * 3;
        int y = gp.tileSize;
        int width = gp.screenWidth - (gp.tileSize * 6);
        int height = gp.tileSize * 3;

        drawSpeakSubWindow(x, y, width, height, npc);
    
        g2.setFont(C059_40);
        g2.setColor(c1);
        x += gp.tileSize;
        y += gp.tileSize;

        if (npc.dialogues[npc.dialogueSet][npc.dialogueIndex] != null) {
            char characters[] = npc.dialogues[npc.dialogueSet][npc.dialogueIndex].toCharArray();
            if (charIndex < characters.length) {
                String s = String.valueOf(characters[charIndex]);
                combinedText = combinedText + s;
                currentDialogue = combinedText;
                charIndex++;
            }
            if (gp.keyH.enterPressed == true) {
                charIndex = 0;
                combinedText = "";
                if (gp.gameState == gp.dialogueState
                    // || gp.gameState == gp.cutsceneState
                ) {
                    npc.dialogueIndex++;
                    gp.keyH.enterPressed = false;
                }
            }
        } else {
            npc.dialogueIndex = 0;
            if (gp.gameState == gp.dialogueState) {
                gp.gameState = gp.playState;
            }
            // if (gp.gameState == gp.cutsceneState) {
            //     gp.csManager.scenePhase++;
            // }
        }

        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, x, y);
            y += 40;
        }
    }

    public void drawCharacterScreen() {
        // CREATE A FRAME 
        final int frameX = gp.tileSize * 4;
        final int frameY = gp.tileSize * 3;
        final int frameWidth = gp.tileSize * 6;
        final int frameHeight = gp.tileSize * 6;

        drawSubWindowStatus(frameX, frameY, frameWidth, frameHeight);

        // TEXT
        g2.setColor(c1);
        g2.setFont(C059_40);
        int textX = frameX + gp.tileSize * 2;
        int textY = frameY + gp.tileSize;
        final int lineHeight = gp.tileSize / 2;
        
        // PLAYER
        g2.drawString("Player", textX, textY);
        textX = frameX + gp.tileSize / 2;
        textY += lineHeight * 2;

        // NAMES
        g2.setFont(C059_20);
        g2.setStroke(new BasicStroke(3));
        g2.drawString("Moedas", textX, textY);
        g2.drawLine(textX, textY + 5, textX + gp.tileSize * 5, textY + 5);

        // VALUES
        int tailX = (frameX + frameWidth) - gp.tileSize / 2;
        String value;

        textY = frameY + gp.tileSize + lineHeight * 2;

        value = String.valueOf(gp.player.coin);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, textX, textY);
    }

    public void drawInventory(Entity entity, boolean cursor) {
        // FRAME
        int frameX;
        int frameY;
        int frameWidth;
        int frameHeight;
        int slotCol;
        int slotRow;

        if (entity == gp.player) {
            frameX = gp.tileSize * 10;
            frameY = gp.tileSize * 3;
            frameWidth = gp.tileSize * 6;
            frameHeight = gp.tileSize * 6;
            slotCol = playerSlotCol;
            slotRow = playerSlotRow;
        } else {
            frameX = gp.tileSize * 4;
            frameY = gp.tileSize * 3;
            frameWidth = gp.tileSize * 6;
            frameHeight = gp.tileSize * 6;
            slotCol = npcSlotCol;
            slotRow = npcSlotRow;
        }

        // SLOT 
        final int slotXstart = frameX + 35;
        final int slotYStart = frameY + 35;
        int slotX = slotXstart;
        int slotY = slotYStart;

        drawSubWindowInventory(frameX, frameY, frameWidth, frameHeight, slotX, slotY, slotXstart, slotYStart);

        slotX = slotXstart;
        slotY = slotYStart;

        // DRAW PLAYER'S ITEMS
        for (int i = 0; i < entity.inventory.size(); i++) {
            if (i == gp.keyH.selectedSlotIndex) {
                g2.setColor(c4);
                g2.fillRoundRect(slotX, slotY, gp.tileSize - 5, gp.tileSize - 5, 20, 20);
            }
            g2.drawImage(entity.inventory.get(i).down1, slotX + 3, slotY + 2, gp.tileSize - 10, gp.tileSize - 10, null);

            slotX += gp.tileSize;

            if (i == 4 || i == 9 || i == 14 || i == 19) {
                slotX = slotXstart;
                slotY += gp.tileSize;
            }
        }

        // CURSOR
        if (cursor == true) {
            int cursorX = slotXstart + (gp.tileSize * slotCol);
            int cursorY = slotYStart + (gp.tileSize * slotRow);
            int cursorWidth = gp.tileSize;
            int cursorHeight = gp.tileSize;

            // DRAW CURSOR
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(3));
            g2.drawRoundRect(cursorX, cursorY, cursorWidth - 5, cursorHeight - 5, 20, 20);

            // DESCRIPTION FRAME
            int dFrameX = frameX;
            int dFrameY = frameY + frameHeight + (gp.tileSize / 2);
            int dFrameWidth = frameWidth;
            int dFrameHeight = gp.tileSize + gp.tileSize / 2;
            
            // DRAW DESCRIPTION TEXT
            int textX = dFrameX + 20;
            int textY = dFrameY + 40;

            int itemIndex = getItemIndexOnSlot(slotCol, slotRow);

            g2.setFont(C059_20);
            if (itemIndex < entity.inventory.size()) {
                drawSubWindowDescription(dFrameX, dFrameY, dFrameWidth, dFrameHeight);
                g2.setColor(c1);
                for (String line : entity.inventory.get(itemIndex).description.split("\n")) {
                    g2.drawString(line, textX, textY + gp.tileSize / 2);
                    textY += 30;
                }
                // DESENHAR PREÇO
                int price = entity.inventory.get(itemIndex).price;
                String text = "" + price;
                textY += 56;
                if (price != 0) {
                    g2.drawString("Preço:", textX, textY);
                    g2.drawString(text, textX + gp.tileSize + gp.tileSize / 4, textY);
                }
            }
        }
        
    }

    public void drawOptionsScreen() {
        int frameX = gp.tileSize * 5;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize * 10;
        int frameHeight = gp.tileSize * 12;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        switch (subState) {
            case 0 -> optionsTop(frameX, frameY);
            case 1 -> optionsControl(frameX, frameY);
            case 2 -> optionsEndGameConfimation(frameX, frameY);
        }
        gp.keyH.spacePressed = false;
    }

    public void drawTransition() {
        counterTransition++;
        g2.setColor(new Color(0, 0, 0, counterTransition * 5));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        if (counterTransition == 50) {
            counterTransition = 0;
            gp.gameState = gp.playState;
            gp.currentMap = gp.eHandler.tempMap;
            gp.player.worldX = gp.tileSize * gp.eHandler.tempCol;
            gp.player.worldY = gp.tileSize * gp.eHandler.tempRow;
            gp.eHandler.previousEventX = gp.player.worldX;
            gp.eHandler.previousEventY = gp.player.worldY;
            
            if (gp.currentMap == 0) {
                gp.map.miniMapOn = true;
            } else {
                gp.map.miniMapOn = false;
            }
        }
    }

    public void drawTradeScreen() {
        switch (subState) {
            case 0 -> tradeSelect();
            case 1 -> tradeBuy();
            case 2 -> tradeSell();
        }
        gp.keyH.spacePressed = false;
    }

    public void drawInvestigationsScreen() { 
        switch (currentNewspaper) {
            case 0:
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/papers/newspaper-1-1.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                g2.drawImage(image, gp.tileSize * 3, gp.tileSize * 2, gp.tileSize * 14, gp.tileSize * 11, null);
                break;
            case 1:
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/papers/newspaper-1-2.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                g2.drawImage(image, gp.tileSize * 3, gp.tileSize * 2, gp.tileSize * 14, gp.tileSize * 11, null);
                break;
        }
    }

    public void tradeSelect() {
        npc.dialogueSet = 0;
        drawDialogueScreen(npc);

        // DESENHAR JANELA
        int x = gp.tileSize * 13;
        int y = gp.tileSize * 4;
        int width = gp.tileSize * 4;
        int height = (int) (gp.tileSize * 3.5);
        drawSubWindow(x, y, width, height);

        // IMAGEM SETA
        try {
            arrow = ImageIO.read(getClass().getResourceAsStream("/res/icon/arrow.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // DESENHAR TEXTOS
        g2.setFont(C059_30);
        x += gp.tileSize / 2 + gp.tileSize / 3;
        y += gp.tileSize;
        g2.drawString("Comprar", x, y);
        if (commandNum == 0) {
            g2.drawImage(arrow, x - 40, y - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.spacePressed == true) {
                subState = 1;
            }
        }
        y += gp.tileSize;
        g2.drawString("Vender", x, y);
        if (commandNum == 1) {
            g2.drawImage(arrow, x - 40, y - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.spacePressed == true) {
                subState = 2;
            }
        }
        y += gp.tileSize;
        g2.drawString("Voltar", x, y);
        if (commandNum == 2) {
            g2.drawImage(arrow, x - 40, y - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.spacePressed == true) {
                commandNum = 0;
                npc.startDialogue(npc, 1);
            }
        }
    }

    public void tradeBuy() {
        // DESENHAR INVENTÁRIO DO PLAYER
        drawInventory(gp.player, false);

        // DESENHAR INVENTÁRIO DO NPC
        drawInventory(npc, true);

        // DESENHAR JANELA DE MOEDAS DO JOGADOR
        int x = gp.tileSize * 4;
        int y = gp.tileSize;
        int width = gp.tileSize * 6;
        int height = gp.tileSize * 2 - gp.tileSize / 2;
        drawSubWindow(x, y, width, height);
        y += 56;
        g2.drawString("Suas moedas: " + gp.player.coin, x + gp.tileSize / 2, y);

        // COMPRAR ITEM
        int itemIndex = getItemIndexOnSlot(npcSlotCol, npcSlotRow);
        if (gp.keyH.spacePressed == true) {
            if (npc.inventory.get(itemIndex).price > gp.player.coin) {
                subState = 0;
                npc.startDialogue(npc, 2);
            } else if (gp.player.inventory.size() == gp.player.maxInventorySize) {
                subState = 0;
                npc.startDialogue(npc, 3);
            } else {
                gp.player.coin -= npc.inventory.get(itemIndex).price;
                gp.player.inventory.add(npc.inventory.get(itemIndex));
            }
        }
    }

    public void tradeSell() {
        // DESENHAR INVENTÁRIO DO PLAYER
        drawInventory(gp.player, true);
        
        int x = gp.tileSize * 10;
        int y = gp.tileSize;
        int width = gp.tileSize * 6;
        int height = gp.tileSize * 2 - gp.tileSize / 2;
        drawSubWindow(x, y, width, height);
        y += 56;
        g2.drawString("Suas moedas: " + gp.player.coin, x + gp.tileSize / 2, y);

        // DESENHAR JANELA DE PREÇO
        int itemIndex = getItemIndexOnSlot(playerSlotCol, playerSlotRow);
        if (itemIndex < gp.player.inventory.size()) {
            int price = gp.player.inventory.get(itemIndex).price;

            // VENDER ITEM
            if (gp.keyH.spacePressed == true && price != 0) {
                gp.player.inventory.remove(itemIndex);
                gp.player.coin += price;
            }
        }
    }

    public void optionsTop(int frameX, int frameY) {
        int textX;
        int textY;

        // TÍTULO
        g2.setFont(C059_60);
        String text = "OPÇÕES";
        textX = getXforCenteredText(text);
        textY = frameY + (gp.tileSize + (gp.tileSize / 2));
        g2.drawString(text, textX, textY);

        // MÚSICA
        g2.setFont(C059_30);
        textX = frameX + gp.tileSize;
        textY += gp.tileSize * 2;
        g2.drawString("MÚSICA:", textX + gp.tileSize / 2, textY);
        g2.drawImage(image, textX - gp.tileSize / 6, textY - 31, 40, 40, null);
        if (commandNum == 0) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
        }

        // EFEITOS SONOROS
        textY += gp.tileSize + (gp.tileSize / 2);
        g2.drawString("SFX",  textX + gp.tileSize / 2, textY);
        switch (gp.se.volumeScale) {
            case 0 -> {
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/icon/sound-0.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            case 1 -> {
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/icon/sound-1.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            case 2 -> {
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/icon/sound-1.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            case 3 -> {
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/icon/sound-2.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            case 4 -> {
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/icon/sound-2.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            case 5 -> {
                try {
                    image = ImageIO.read(getClass().getResourceAsStream("/res/icon/sound-3.png"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        g2.drawImage(image, textX - gp.tileSize / 6, textY - 31, 40, 40, null);
        if (commandNum == 1) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
        }

        // CONTROLES
        textY += gp.tileSize + (gp.tileSize / 2);
        g2.drawString("CONTROLES", textX + gp.tileSize / 2, textY); 
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/icon/control.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        g2.drawImage(image, textX - gp.tileSize / 6, textY - 31, 40, 40, null);
        if (commandNum == 2) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.spacePressed == true) {
                subState = 1;
                commandNum = 0;
            }
        }
        
        // FIM DE JOGO
        textY += gp.tileSize + (gp.tileSize / 2);
        g2.drawString("FIM DE JOGO", textX, textY);
        if (commandNum == 3) {
            g2.drawImage(arrow, textX - 40, textY - 26, gp.tileSize / 2, gp.tileSize / 2, null);
            if (gp.keyH.spacePressed == true) {
                subState = 2;
                commandNum = 0;
            }
        }

        // VOLUME DA MÚSICA
        textX = frameX + gp.tileSize * 6;
        textY = frameY + gp.tileSize * 3;
        g2.setFont(new Font("SansSerif", Font.PLAIN, 30));
        g2.drawString("\u25C0", textX, textY + gp.tileSize / 2 - 8);
        g2.drawString("\u25B6", textX + gp.tileSize * 3 + gp.tileSize / 6, textY + gp.tileSize / 2 - 8);
        g2.drawRect(textX + gp.tileSize / 2, textY, 160, gp.tileSize / 2);
        int volumeWidth = 32 * gp.music.volumeScale;
        g2.fillRect(textX + gp.tileSize / 2, textY, volumeWidth, gp.tileSize / 2);

        // VOLUME DOS EFEITOS SONOROS
        textY += gp.tileSize + (gp.tileSize / 2);
        g2.drawString("\u25C0", textX, textY + gp.tileSize / 2 - 8);
        g2.drawString("\u25B6", textX + gp.tileSize * 3 + gp.tileSize / 6, textY + gp.tileSize / 2 - 8);
        g2.drawRect(textX + gp.tileSize / 2, textY, 160, gp.tileSize / 2);
        volumeWidth = 32 * gp.se.volumeScale;
        g2.fillRect(textX + gp.tileSize / 2, textY, volumeWidth, gp.tileSize / 2);
    }

    public void optionsControl(int frameX, int frameY) {
        int textX;
        int textY;

        // IMAGEM SETA
        try {
            arrow = ImageIO.read(getClass().getResourceAsStream("/res/icon/arrow.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // TÍTULO
        g2.setFont(C059_60);
        String text = "CONTROLES";
        textX = getXforCenteredText(text);
        textY = frameY + (gp.tileSize + (gp.tileSize / 2));
        g2.drawString(text, textX, textY);

        // CONTROLES
        g2.setFont(C059_30);
        textX = frameX + gp.tileSize;
        textY += gp.tileSize * 2;
        g2.drawString("MOVIMENTAÇÃO", textX, textY);
        textY += gp.tileSize;
        g2.drawString("CONFIRMAR", textX, textY);
        textY += gp.tileSize;
        g2.drawString("STATUS", textX, textY);
        textY += gp.tileSize;
        g2.drawString("PAUSAR", textX, textY);
        textY += gp.tileSize;
        g2.drawString("OPÇÕES", textX, textY);

        textX = frameX + gp.tileSize * 7;
        textY = frameY + ((gp.tileSize * 3) + (gp.tileSize / 2));
        g2.drawString("WASD", textX, textY);
        textY += gp.tileSize;
        g2.drawString("SPACE", textX, textY);
        textY += gp.tileSize;
        g2.drawString("C", textX, textY);
        textY += gp.tileSize;
        g2.drawString("P", textX, textY);
        textY += gp.tileSize;
        g2.drawString("ESC", textX, textY);

        // VOLTAR
        textX = frameX + gp.tileSize;
        textY = frameY + (gp.tileSize * 11);
        g2.drawString("VOLTAR", textX, textY);
        if (commandNum == 0) {
            g2.drawImage(arrow, textX - 40, textY - 31, 40, 40, null);
            if (gp.keyH.spacePressed == true) {
                subState = 0;
                commandNum = 2;
            }
        }
    }

    public void optionsEndGameConfimation(int frameX, int frameY) {
        int textX = frameX + gp.tileSize;
        int textY = frameY + gp.tileSize * 3;

        g2.setFont(C059_30);
        currentDialogue = "SAIR DO JOGO E RETORNAR À\nTELA DE TÍTULO?";

        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, textX, textY);
            textY += 40;
        }

        // IMAGEM SETA
        try {
            arrow = ImageIO.read(getClass().getResourceAsStream("/res/icon/arrow.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // SIM
        String text = "SIM";
        textX = getXforCenteredText(text);
        textY = frameY + (gp.tileSize * 10);
        g2.drawString(text, textX, textY);
        if (commandNum == 0) {
            g2.drawImage(arrow, textX - 40, textY - 31, 40, 40, null);
            if (gp.keyH.spacePressed == true) {
                subState = 0;
                commandNum = 0;
                gp.gameState = gp.titleState;
                gp.stopMusic();
            }
        }

        // NÃO
        text = "NÃO";
        textX = getXforCenteredText(text);
        textY = frameY + (gp.tileSize * 11);
        g2.drawString(text, textX, textY);
        if (commandNum == 1) {
            g2.drawImage(arrow, textX - 40, textY - 31, 40, 40, null);
            if (gp.keyH.spacePressed == true) {
                subState = 0;
                commandNum = 3;
            }
        }
    }

    public void drawSpeakSubWindow(int x, int y, int width, int height, Entity npc) {
        g2.setColor(c2);
        g2.fillRect(x, y, width, height);

        g2.setColor(c1);
        g2.setStroke(new BasicStroke(5));
        g2.drawRect(x, y, width, height);
        g2.drawRect(x + 13, y + 15, width - 26, height - 30);

        for (int i = 0; i < gp.npc[1].length; i++) {
            if (gp.npc[gp.currentMap][i] == npc) {
                g2.setColor(c3);
                g2.fillRect(x + 13, y + 15, x - 26, height - 30);

                g2.setColor(c1);
                g2.setStroke(new BasicStroke(5));
                g2.drawRect(x + 13, y + 15, x - 26, height - 30);

                g2.drawImage(gp.npc[gp.currentMap][i].down1, x + gp.tileSize / 2, y + gp.tileSize / 2, gp.tileSize * 2, gp.tileSize * 2, null);
            } else {
                g2.setColor(Color.CYAN);
                int[] xPoints1 = {x + 18, x + 23, x + 18};
                int[] yPoints1 = {y + 20, y + 20, y + 25};
                int nPoints1 = 3;
                g2.drawPolygon(xPoints1, yPoints1, nPoints1);

                g2.setColor(Color.GREEN);
                int[] xPoints2 = {x + 18, x + 23, x + 18};
                int[] yPoints2 = {y + gp.tileSize * 3 - 20, y + gp.tileSize * 3 - 20, y + gp.tileSize * 3 - 25};
                int nPoints2 = 3;
                g2.drawPolygon(xPoints2, yPoints2, nPoints2);
            }
        }

        g2.setColor(Color.GREEN);
        int[] xPoints3 = {x + gp.tileSize * 14 - 18, x + gp.tileSize * 14 - 23, x + gp.tileSize * 14 - 18};
        int[] yPoints3 = {y + 20, y + 20, y + 25};
        int nPoints3 = 3;
        g2.drawPolygon(xPoints3, yPoints3, nPoints3);

        g2.setColor(Color.CYAN);
        int[] xPoints4 = {x + gp.tileSize * 14 - 23, x + gp.tileSize * 14 - 18, x + gp.tileSize * 14 - 18};
        int[] yPoints4 = {y + gp.tileSize * 3 - 20, y + gp.tileSize * 3 - 20, y + gp.tileSize * 3 - 25};
        int nPoints4 = 3;
        g2.drawPolygon(xPoints4, yPoints4, nPoints4);
    }

    public void drawSubWindow(int x, int y, int width, int height) {
        g2.setColor(c5);
        g2.fillRoundRect(x, y, width, height, 30, 30);

        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x, y, width, height, 30, 30);
    }

    public void drawSubWindowStatus(int x, int y, int width, int height) {
        g2.setColor(c2);
        g2.fillRect(x, y, width, height);

        g2.setColor(c1);
        g2.setStroke(new BasicStroke(5));
        g2.drawRect(x, y, width, height);
        g2.drawRect(x + 13, y + 15, width - 26, height - 30); 

        g2.setColor(Color.CYAN);
        int[] xPoints1 = {x + 18, x + 23, x + 18};
        int[] yPoints1 = {y + 20, y + 20, y + 25};
        int nPoints1 = 3;
        g2.drawPolygon(xPoints1, yPoints1, nPoints1);

        g2.setColor(Color.GREEN);
        int[] xPoints2 = {x + 18, x + 23, x + 18};
        int[] yPoints2 = {y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 25};
        int nPoints2 = 3;
        g2.drawPolygon(xPoints2, yPoints2, nPoints2);

        g2.setColor(Color.GREEN);
        int[] xPoints3 = {x + gp.tileSize * 6 - 18, x + gp.tileSize * 6 - 23, x + gp.tileSize * 6 - 18};
        int[] yPoints3 = {y + 20, y + 20, y + 25};
        int nPoints3 = 3;
        g2.drawPolygon(xPoints3, yPoints3, nPoints3);

        g2.setColor(Color.CYAN);
        int[] xPoints4 = {x + gp.tileSize * 6 - 23, x + gp.tileSize * 6 - 18, x + gp.tileSize * 6 - 18};
        int[] yPoints4 = {y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 25};
        int nPoints4 = 3;
        g2.drawPolygon(xPoints4, yPoints4, nPoints4);
    }

    public void drawSubWindowInventory(int x, int y, int width, int height, int slotX, int slotY, int slotXstart, int slotYstart) {
        g2.setColor(c2);
        g2.fillRect(x, y, width, height);

        g2.setColor(c1);
        g2.setStroke(new BasicStroke(5));
        g2.drawRect(x, y, width, height);
        g2.drawRect(x + 13, y + 15, width - 26, height - 30); 

        g2.setColor(Color.RED);
        int[] xPoints1 = {x + 18, x + 23, x + 18};
        int[] yPoints1 = {y + 20, y + 20, y + 25};
        int nPoints1 = 3;
        g2.drawPolygon(xPoints1, yPoints1, nPoints1);

        g2.setColor(Color.PINK);
        int[] xPoints2 = {x + 18, x + 23, x + 18};
        int[] yPoints2 = {y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 25};
        int nPoints2 = 3;
        g2.drawPolygon(xPoints2, yPoints2, nPoints2);

        g2.setColor(Color.PINK);
        int[] xPoints3 = {x + gp.tileSize * 6 - 18, x + gp.tileSize * 6 - 23, x + gp.tileSize * 6 - 18};
        int[] yPoints3 = {y + 20, y + 20, y + 25};
        int nPoints3 = 3;
        g2.drawPolygon(xPoints3, yPoints3, nPoints3);

        g2.setColor(Color.RED);
        int[] xPoints4 = {x + gp.tileSize * 6 - 23, x + gp.tileSize * 6 - 18, x + gp.tileSize * 6 - 18};
        int[] yPoints4 = {y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 20, y + gp.tileSize * 6 - 25};
        int nPoints4 = 3;
        g2.drawPolygon(xPoints4, yPoints4, nPoints4);

        for (int i = 0; i < gp.player.maxInventorySize; i++) {
            g2.setColor(c1);
            g2.setStroke(new BasicStroke(5));
            g2.drawRoundRect(slotX, slotY, gp.tileSize - 5, gp.tileSize - 5, 20, 20);
            g2.setColor(c3);
            g2.fillRoundRect(slotX, slotY, gp.tileSize - 5, gp.tileSize - 5, 20, 20);

            slotX += gp.tileSize;

            if (i == 4 || i == 9 || i == 14 || i == 19) {
                slotX = slotXstart;
                slotY += gp.tileSize;
            }
        }
    }

    public void drawSubWindowInventorySmall(int x, int y, int width, int height, int slotX, int slotY) {
        g2.setColor(c2);
        g2.fillRect(x, y, width, height);

        g2.setColor(c1);
        g2.setStroke(new BasicStroke(5));
        g2.drawRect(x, y, width, height);
        g2.drawRect(x + 10, y + 10, width - 20, height - 20); 

        for (int i = 0; i < 5; i++) {
            g2.setColor(c1);
            g2.setStroke(new BasicStroke(5));
            g2.drawRoundRect(slotX , slotY, gp.tileSize - 5, gp.tileSize - 5, 20, 20);
            g2.setColor(c3);
            g2.fillRoundRect(slotX, slotY, gp.tileSize - 5, gp.tileSize - 5, 20, 20);

            slotX += gp.tileSize;
        }
    }

    public void drawSubWindowDescription(int x, int y, int width, int height) {
        g2.setColor(c2);
        g2.fillRect(x, y, width, height * 2);

        g2.setColor(c1);
        g2.setStroke(new BasicStroke(5));
        g2.drawRect(x, y, width, height * 2);
        g2.drawRect(x + 10, y + 10, width - 20, height * 2 - 20);
        g2.drawString("Descrição", x + gp.tileSize * 2 + gp.tileSize / 5, y + gp.tileSize / 2 + gp.tileSize / 10);

    }

    public void addMessage(String text) {
        message.add(text);
        messageCounter.add(0);
    }

    public int getItemIndexOnSlot(int slotCol, int slotRow) {
        int itemIndex = slotCol + (slotRow * 5);
        return itemIndex;
    }

    public int getXforCenteredText(String text) {
        int lenght = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth / 2 - lenght / 2;
        return  x;
    }

    public int getXforAlignToRightText(String text, int tailX) {
        int lenght = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = tailX - lenght;
        return  x;
    }
}