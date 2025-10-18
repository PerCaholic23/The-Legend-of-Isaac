import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class UI{
    GamePanel gp;
    Font upheaval;

    private long startTime;
    private long timeLimit = 180000; //3 mins
    private boolean timeUp = false;

    BufferedImage threeHeart, twoHeart, oneHeart, noHeart;

    public int currentLife = 3;
    public int commandNum = 0;

    public UI(GamePanel gp){
        this.gp = gp;
        loadFont();
        loadUiImage();
        resetTimer();
    }

    public void loadUiImage(){
        try {
            threeHeart = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Ui/Heart/heart1.png"));
            twoHeart = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Ui/Heart/heart2.png"));
            oneHeart = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Ui/Heart/heart3.png"));
            noHeart = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Ui/Heart/heart4.png"));
        } catch (Exception e) {
        }
    }

    public void loadFont(){
        try {
            InputStream is = getClass().getResourceAsStream("/Assets/Font/upheavtt.ttf");
            upheaval = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(32f);
        } catch (Exception e) {
            e.printStackTrace();
            upheaval = new Font("Arial", Font.BOLD, 32);
        }
    }

    public void resetTimer() {
        startTime = System.currentTimeMillis();
        timeUp = false;
    }

    public void draw(Graphics2D g2){
        if(gp.gameState == gp.titleState){
            drawTitleState(g2);
        }

        if(gp.gameState == gp.playState){
            drawPlayState(g2);
        }

        if(gp.gameState == gp.gameOverState){
            drawGameOverState(g2);
        }

        if(gp.gameState == gp.winState){
            drawWinState(g2);
        }

    }

    public boolean isTimeUp() {
        return timeUp;
    }

    public void drawTitleState(Graphics2D g2){   
        //BG COLOR
        g2.setColor(new Color(67,63,90));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        //GAME TITLE
        g2.setFont(upheaval.deriveFont(50f));
        g2.setColor(Color.white);
        String text = "The Legend of Isaac";
        int panelCenterX = gp.screenWidth / 2;
        int textWidth = g2.getFontMetrics().stringWidth(text);
        int x = panelCenterX - textWidth / 2;
        int y = 150;
        g2.drawString(text, x, y);

        //GAME MENU
        g2.setFont(upheaval.deriveFont(25f));
        text = "START";
        textWidth = g2.getFontMetrics().stringWidth(text);
        int xMenu = panelCenterX - textWidth / 2;
        int yMenu = 300;
        g2.drawString(text, xMenu, yMenu);
        if(commandNum == 0){
            g2.drawString(">", x-gp.tileSize, yMenu);
        }

        text = "QUIT";
        textWidth = g2.getFontMetrics().stringWidth(text);
        xMenu = panelCenterX - textWidth / 2;
        yMenu = 350;
        g2.drawString(text, xMenu, yMenu);
        if(commandNum == 1){
            g2.drawString(">", x-gp.tileSize, yMenu);
        }

    }

    public void drawPlayState(Graphics2D g2){
        int x = 70;
        int y = 65;

        if(gp.player.getPlayerLife() == 3){
            g2.drawImage(threeHeart, x, y, 48*2, 16*2, null);
        }else if(gp.player.getPlayerLife() == 2){
            g2.drawImage(twoHeart, x, y, 48*2, 16*2, null);
        }else if(gp.player.getPlayerLife() == 1){
            g2.drawImage(oneHeart, x, y, 48*2, 16*2, null);
        }else if(gp.player.getPlayerLife() == 0){
            g2.drawImage(noHeart, x, y, 48*2, 16*2, null);
        }else if(gp.player.getPlayerLife() < 0){
            gp.gameState = gp.gameOverState;
        }
        
        //Draw timer
        g2.setFont(upheaval);
        g2.setColor(Color.white);

        // Remaining time (in milliseconds)
        long elapsed = System.currentTimeMillis() - startTime;
        long remaining = timeLimit - elapsed;

        if (remaining <= 0) {
            remaining = 0;
            timeUp = true;
        }

        int seconds = (int) (remaining / 1000) % 60;
        int minutes = (int) (remaining / 60000);

        String timeText = String.format("%02d:%02d", minutes, seconds);

        g2.drawString(timeText, gp.screenWidth - 150, 90);

        if (timeUp) {
            gp.gameState = gp.gameOverState;
        }
    }

    public void drawGameOverState(Graphics2D g2){
        //BG COLOR
        g2.setColor(new Color(67,63,90));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        //GAME TITLE
        g2.setFont(upheaval.deriveFont(50f));
        g2.setColor(Color.white);
        String text = "YOU HAVE FAILED";
        int panelCenterX = gp.screenWidth / 2;
        int textWidth = g2.getFontMetrics().stringWidth(text);
        int x = panelCenterX - textWidth / 2;
        int y = 150;
        g2.drawString(text, x, y);

        //GAME MENU
        g2.setFont(upheaval.deriveFont(25f));
        text = "RESURRECT";
        textWidth = g2.getFontMetrics().stringWidth(text);
        int xMenu = panelCenterX - textWidth / 2;
        int yMenu = 300;
        g2.drawString(text, xMenu, yMenu);
        if(commandNum == 0){
            g2.drawString(">", x-gp.tileSize, yMenu);
        }

        text = "GIVE UP";
        textWidth = g2.getFontMetrics().stringWidth(text);
        xMenu = panelCenterX - textWidth / 2;
        yMenu = 350;
        g2.drawString(text, xMenu, yMenu);
        if(commandNum == 1){
            g2.drawString(">", x-gp.tileSize, yMenu);
        }
    }

    public void drawWinState(Graphics2D g2){
        //BG COLOR
        g2.setColor(new Color(67,63,90));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        //GAME TITLE
        g2.setFont(upheaval.deriveFont(50f));
        g2.setColor(Color.white);
        String text = "YOU'VE KILL HIM";
        int panelCenterX = gp.screenWidth / 2;
        int textWidth = g2.getFontMetrics().stringWidth(text);
        int x = panelCenterX - textWidth / 2;
        int y = 150;
        g2.drawString(text, x, y);

        //GAME MENU
        g2.setFont(upheaval.deriveFont(25f));
        text = "I CAN KILL HIM AGAIN";
        textWidth = g2.getFontMetrics().stringWidth(text);
        int xMenu = panelCenterX - textWidth / 2;
        int yMenu = 300;
        g2.drawString(text, xMenu, yMenu);
        if(commandNum == 0){
            g2.drawString(">", x-gp.tileSize, yMenu);
        }

        text = "ASCEND TO UPHEAVAL";
        textWidth = g2.getFontMetrics().stringWidth(text);
        xMenu = panelCenterX - textWidth / 2;
        yMenu = 350;
        g2.drawString(text, xMenu, yMenu);
        if(commandNum == 1){
            g2.drawString(">", x-gp.tileSize, yMenu);
        }
    }
}
