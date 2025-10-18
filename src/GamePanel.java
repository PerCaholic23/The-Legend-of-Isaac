import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable{
    // SCREEN SETTINGS
    final int originalTileSize = 16; //16 x 16 Tiles
    final int scale = 3;
    
    public final int tileSize = originalTileSize * scale; //48 x 48
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;

    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int gameOverState = 2;
    public final int winState = 3;
    

    public Enemy[] enemies; // holds all enemies in the current room
    public Boss boss;


    int FPS = 60; //create FPS
    int stage = 1;
    boolean gameWon = false;


    TileManager tileM = new TileManager(this);
    KeyHandler keyH = new KeyHandler(this);
    Sound sound = new Sound();
    public CollisionChecker cChecker = new CollisionChecker(this);
    public UI ui = new UI(this);
    Thread gameThread;
    Player player = new Player(this, keyH);
    //Enemy enemy = new Enemy(this, 200, 200);
    Orb orb;
    

    boolean transitioning = false;
    long lastTransitionTime = 0;

    public void checkRoomTransition() {
        if (gameWon) return; // stop checking if already won

        long now = System.currentTimeMillis();
        if (now - lastTransitionTime < 500) return;

        int doorTriggerY = tileSize / 2;
        if (player.y < doorTriggerY) {
            if (stage < 4) {
                stage++;
                tileM.loadRandomMap(); // load new map
                player.y = screenHeight - tileSize * 2; // move player to bottom
                //System.out.println(player.y);
                lastTransitionTime = now;
                System.out.println("Entered Stage: " + stage);

                // Reset door if needed
                tileM.doorOpen = false;

                // Spawn enemies for the new room
                if(stage < 4){
                    spawnEnemies();
                }else{
                    System.out.println("Boss is heere");
                }
                

                // Respawn orb in the new room
                orb.randomizePosition();

                if(stage == 4){
                    boss = new Boss(this, 100, 100);
                    tileM.replaceTopDoorWithWall();
                }
            } else {
                gameWon = true;
            }
        }
    }

    public void spawnEnemies() {
        int minEnemies = 1;
        int maxEnemies = 3 + stage; // you can adjust this range as you like
        int enemyCount = minEnemies + (int)(Math.random() * (maxEnemies - minEnemies + 1));
        enemies = new Enemy[enemyCount];

        for (int i = 0; i < enemyCount; i++) {
            int ex = (int)(Math.random() * (screenWidth - tileSize));
            int ey = (int)(Math.random() * (screenHeight - tileSize));
            enemies[i] = new Enemy(this, ex, ey);
        }
    }


    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void setupGame(){
        orb = new Orb(this);
        stage = 1;
        gameState = titleState;
        spawnEnemies();
    }

    public void resetGame() {
        stage = 1;
        gameWon = false;

        // Reset player position and stats
        player.x = screenWidth / 2 - tileSize / 2; // start at center
        player.y = screenHeight - tileSize * 2;    // bottom of screen
        player.life = 3;

        // Reset map
        tileM.loadRandomMap();
        tileM.doorOpen = false;

        // Reset enemies
        spawnEnemies();

        // Reset orb
        orb.randomizePosition();
        orb.pickedUp = false;

        // Reset other states
        lastTransitionTime = 0;
        
        keyH.resetKeys();
        ui.resetTimer();
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run(){

        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while(gameThread != null){

            //Limit fps(delta method)
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime)/drawInterval;
            lastTime = currentTime;

            if(delta >= 1){
                update();
                repaint();
                delta--;
            } 
        }
    }

    public void update(){
        if(gameState == playState){
            player.update();
            for (Enemy e : enemies) e.update();
            orb.update();
            if(stage == 4){
                boss.update();
            }

            // Check pickup
            if (!orb.pickedUp && Math.abs(player.x - orb.x) < tileSize && Math.abs(player.y - orb.y) < tileSize) {
                orb.pickedUp = true;
                if(player.getPlayerLife() < 3){
                    player.plusPlayerLife();
                }

                boolean allDead = true;
                if(stage == 4){
                    boss.update();
                    if(boss.alive){
                        playSE(1);
                        boss.takeDamage();
                        boss.flash();
                    }

                    if (boss.alive) {
                        allDead = false;
                    }
                }

                

                // Damage enemies
                for (Enemy e : enemies) {
                    if (e.alive){
                        playSE(1);
                        e.takeDamage();
                        e.flash();
                    }
                }

                
                for (Enemy e : enemies) {
                    if (e.alive) {
                        allDead = false;
                        break;
                    }
                }
                if (allDead) {
                    playSE(3);
                    tileM.doorOpen = true; // <-- open the door
                    if(stage == 4){
                        System.out.println("YOU WIN");
                        gameState = winState;
                        
                    }
                }
            }
            checkRoomTransition();
        }        
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;

        if(gameState == titleState){
            ui.draw(g2);
        }

        if(gameState == gameOverState){
            ui.draw(g2);
        }

        if(gameState == winState){
            ui.draw(g2);
        }

        else if(gameState == playState){
            tileM.draw(g2);

            orb.draw(g2);
            player.draw(g2);
            for (Enemy e : enemies) e.draw(g2);
            if(stage == 4){
                boss.draw(g2);
            }

            ui.draw(g2);
            
            g2.dispose();
        }

        
    }

    public void playMusic(int i){
        sound.setFile(i);
        sound.play();
        sound.loop();
    }

    public void stopMusic(){
        sound.stop();
    }

    public void playSE(int i){ //Sound Effect
        sound.setFile(i);
        sound.play();
    }
}
