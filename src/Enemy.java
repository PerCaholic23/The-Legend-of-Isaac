import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Enemy{
    GamePanel gp;
    public int x, y;
    public int hitCount = 0;
    public boolean alive = true;
    public BufferedImage whiteSprite; // white flash image
    private boolean flashing = false;
    private int flashCounter = 0;
    private int flashDuration = 15; // frames to show white sprite
    private int hitboxPadding = 6;

    private long lastAttackTime = 0;
    private long attackCooldown = 1000;


    int speed = 2;

    BufferedImage[] frames = new BufferedImage[4]; // 4 animation frames
    int currentFrame = 0;
    int frameCounter = 0; // controls animation speed

    public Enemy(GamePanel gp, int x, int y) {
        this.gp = gp;
        this.x = x;
        this.y = y;

        int minSpeed = 1;
        int maxSpeed = gp.player.speed - 2;
        this.speed = minSpeed + (int)(Math.random() * (maxSpeed - minSpeed + 1));

        try {
            frames[0] = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Enemy/Enemy1/Floater1.png"));
            frames[1] = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Enemy/Enemy1/Floater2.png"));
            frames[2] = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Enemy/Enemy1/Floater3.png"));
            frames[3] = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Enemy/Enemy1/Floater4.png"));
            whiteSprite = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Enemy/Enemy1/Floater_hit.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean checkPlayerCollision() {
        int enemySize = gp.tileSize - 2 * hitboxPadding; // smaller than sprite
        int playerSize = gp.tileSize; // or use player's own hitbox size

        // Enemy hitbox coordinates
        int ex = x + hitboxPadding;
        int ey = y + hitboxPadding;

        // Check rectangle overlap
        boolean collisionX = ex + enemySize > gp.player.x && ex < gp.player.x + playerSize;
        boolean collisionY = ey + enemySize > gp.player.y && ey < gp.player.y + playerSize;

        return collisionX && collisionY;
    }


    public void flash() {
        flashing = true;
        flashCounter = 0;
    }


    public void update() {
        if (!alive) return;

        // animate
        frameCounter++;
        if (frameCounter > 10) { // change frame every 10 updates (~6 FPS if 60 FPS game)
            currentFrame++;
            if (currentFrame >= frames.length) currentFrame = 0;
            frameCounter = 0;
        }

        if (flashing) {
            flashCounter++;
            if (flashCounter >= flashDuration) {
                flashing = false; // back to normal sprite
            }
        }

        if (gp.player.x < x) x -= speed;
        if (gp.player.x > x) x += speed;
        if (gp.player.y < y) y -= speed;
        if (gp.player.y > y) y += speed;

        if (checkPlayerCollision()) {
        long now = System.currentTimeMillis();
        if (now - lastAttackTime >= attackCooldown) {
            System.out.println("hit");
            gp.playSE(2);
            gp.player.substractPlayerLife();
            lastAttackTime = now;
        }
    }
        
    }

    public void draw(Graphics2D g2) {
        if (!alive) return;
        if (flashing) {
            g2.drawImage(whiteSprite, x, y, gp.tileSize, gp.tileSize, null);
        } else {
            g2.drawImage(frames[currentFrame], x, y, gp.tileSize, gp.tileSize, null);
        }
    }

    public void takeDamage() {
        hitCount++;
        if (hitCount >= 3) alive = false;
    }
}
