
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Player extends Entity{
    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues(){
        x = 480;
        y = 480;
        life = 3;
        speed = 4;
        direction = "down";
    }

    public void substractPlayerLife(){
        life-=1;
    }

    public void plusPlayerLife(){
        life+=1;
    }

    public int getPlayerLife(){
        return life;
    }

    public void getPlayerImage(){
        try {
            idle1 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/Idle1.png"));
            idle2 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/Idle2.png"));
            up1 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/Walking1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/Walking2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/Walking1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/Walking2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/WalkingLeft1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/WalkingLeft2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/WalkingRight1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Player/WalkingRight2.png"));
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update(){
        if(keyH.upPressed == true){
            direction = "up";
            
            
        }else if(keyH.downPressed == true){
            direction = "down";
            
            
        }else if(keyH.leftPressed == true){
            direction = "left";
            
        }else if(keyH.rightPressed == true){
            direction = "right";
            
        }else{
            direction = "idle";
        }

        //Check tile collision
        collisionOn = false;
        gp.cChecker.checkTile(this);

        //if collision player can move
        if(collisionOn == false){
            switch(direction){
                case "up":
                    y -= speed;
                    break;
                case "down":
                    y += speed;
                    break;
                case "left":
                    x -= speed;
                    break;
                case "right":
                    x += speed;
                    break;           
            }
        }

        spriteCounter++;
        if(spriteCounter > 12){
            if(spriteNum == 1){
                spriteNum = 2;
            }else if(spriteNum == 2){
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
        
    }

    public void draw(Graphics2D g2){
        //g2.setColor(Color.white);
        //g2.fillRect(x, y, gp.tileSize, gp.tileSize);
        BufferedImage image = null;


        switch(direction){
            case "idle": 
                if(spriteNum == 1){
                    image = idle1; 
                }
                if(spriteNum == 2){
                    image = idle2; 
                }
                break;
            case "up": 
                if(spriteNum == 1){
                    image = up1; 
                }
                if(spriteNum == 2){
                    image = up2; 
                }
                break;
            case "down": 
                if(spriteNum == 1){
                    image = down1; 
                }
                if(spriteNum == 2){
                    image = down2; 
                }    
                break;
            case "left": 
                if(spriteNum == 1){
                    image = left1; 
                }
                if(spriteNum == 2){
                    image = left2; 
                }
                break;
            case "right": 
                if(spriteNum == 1){
                    image = right1; 
                }
                if(spriteNum == 2){
                    image = right2; 
                }
                break;
        }
        g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
    }
}