import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Orb {
    GamePanel gp;
    public int x, y;
    public boolean pickedUp = false;

    BufferedImage[] frames = new BufferedImage[4]; // 4 animation frames
    int currentFrame = 0;
    int frameCounter = 0;

    int respawnTimer = 0; // frames since pickup
    int respawnDelay = 120; // ~2 seconds at 60 FPS

    public Orb(GamePanel gp) {
        this.gp = gp;
        randomizePosition();

        try {
            frames[0] = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Pickup/Orb/Orb1.png"));
            frames[1] = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Pickup/Orb/Orb2.png"));
            frames[2] = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Pickup/Orb/Orb3.png"));
            frames[3] = ImageIO.read(getClass().getResourceAsStream("/Assets/Sprites/Pickup/Orb/Orb4.png"));
            //System.out.println("Orb frame 0: " + frames[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update() {
        // animate
        frameCounter++;
        if (frameCounter > 10) {
            currentFrame++;
            if (currentFrame >= frames.length) currentFrame = 0;
            frameCounter = 0;
        }

        // handle respawn
        if (pickedUp) {
            //gp.playSE(1);
            respawnTimer++;
            if (respawnTimer >= respawnDelay) {
                pickedUp = false;
                randomizePosition();
                respawnTimer = 0;
            }
        }
    }

    public void draw(Graphics2D g2) {
        if (!pickedUp) {
            g2.drawImage(frames[currentFrame], x, y, gp.tileSize, gp.tileSize, null);
        }
    }

    public void randomizePosition() {
        int col, row;

        do {
            col = (int)(Math.random() * gp.maxScreenCol);
            row = (int)(Math.random() * gp.maxScreenRow);
            // Check if the tile at this position is walkable (no collision)
        } while (gp.tileM.tile[gp.tileM.mapTileNum[col][row]].collision);

        x = col * gp.tileSize;
        y = row * gp.tileSize;
        System.out.println("Orb spawned at: " + x + ", " + y);
    }
}
