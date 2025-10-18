import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;

public class TileManager{
    GamePanel gp;
    public Tile[] tile;
    public int mapTileNum[][];
    public boolean doorOpen = false;


    public TileManager(GamePanel gp){
        this.gp = gp;
        tile = new Tile[20]; //create 10 kinds of tiles
        mapTileNum = new int[gp.maxScreenCol][gp.maxScreenRow];
        getTileImage();
        loadRandomMap();
        //loadMap("/Map/map1.txt");
    }

    public void loadRandomMap() {
        int mapCount = 6; // total number of map files you have
        int randomIndex = (int)(Math.random() * mapCount) + 1; // pick 1–6
        String path = "Assets/Map/map" + randomIndex + ".txt";
        System.out.println("Loading: " + path);
        loadMap(path);
    }


    public void getTileImage(){
        try {
            //Wall corner
            tile[0] = new Tile();
            tile[0].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/WallBorder/WallBorder1.png"));
            tile[0].collision = true;

            tile[1] = new Tile();
            tile[1].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/WallBorder/WallBorder3.png"));
            tile[1].collision = true;

            tile[2] = new Tile();
            tile[2].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/WallBorder/WallBorder2.png"));
            tile[2].collision = true;

            tile[3] = new Tile();
            tile[3].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/WallBorder/WallBorder4.png"));
            tile[3].collision = true;

            //Wall
            tile[4] = new Tile();
            tile[4].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Wall/Wall1.png"));
            tile[4].collision = true;

            tile[5] = new Tile();
            tile[5].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Wall/Wall2.png"));
            tile[5].collision = true;

            //Ground
            tile[6] = new Tile();
            tile[6].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Ground/Ground.png"));

            //Corner
            tile[7] = new Tile();
            tile[7].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Corner/Corner1.png"));

            tile[8] = new Tile();
            tile[8].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Corner/Corner2.png"));

            tile[9] = new Tile();
            tile[9].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Corner/Corner3.png"));

            tile[10] = new Tile();
            tile[10].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Corner/Corner4.png"));

            //Border
            tile[11] = new Tile();
            tile[11].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Border/Border1.png"));

            tile[12] = new Tile();
            tile[12].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Border/Border2.png"));

            tile[13] = new Tile();
            tile[13].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Border/Border3.png"));

            tile[14] = new Tile();
            tile[14].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Border/Border4.png"));

            tile[15] = new Tile();
            tile[15].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Door/Door1.png"));
            //tile[15].collision = true;

            tile[16] = new Tile();
            tile[16].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Obstacle/brick.png"));
            tile[16].collision = true;

            tile[17] = new Tile();
            tile[17].image = ImageIO.read(getClass().getResourceAsStream("Assets/Sprites/Tiles/Door/Door7.png"));

        } catch (IOException e) {
            e.printStackTrace();
            
        }
    }

    public void loadMap(String filePath){
        try {
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;

            while(col < gp.maxScreenCol && row < gp.maxScreenRow){
                String line = br.readLine();

                while(col < gp.maxScreenCol){
                    String numbers[] = line.split(" ");
                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[col][row] = num;
                    col++;
                }

                if(col == gp.maxScreenCol){
                    col = 0;
                    row++;
                }
            }
            br.close();

        } catch (Exception e) {

        }
    }

    public void replaceTopDoorWithWall() {
        int doorTileNum = 15; // your door tile ID
        int wallTileNum = 4;  // or any wall tile you prefer

        for (int col = 0; col < gp.maxScreenCol; col++) {
            int tileNum = mapTileNum[col][0]; // top row
            if (tileNum == doorTileNum) {
                mapTileNum[col][0] = wallTileNum;
            }
        }
    }


    public void draw(Graphics2D g2){
        //g2.drawImage(tile[0].image, 0, 0, gp.tileSize, gp.tileSize, null);
        //g2.drawImage(tile[1].image, 48, 0, gp.tileSize, gp.tileSize, null);
        //g2.drawImage(tile[2].image, 96, 0, gp.tileSize, gp.tileSize, null);

        int col = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while(col < gp.maxScreenCol && row < gp.maxScreenRow){
            int tileNum = mapTileNum[col][row];

            if (tileNum == 15 && doorOpen) {
                tileNum = 17; // opened door tile index
            }//////////////////fixeddddddd if it wriong

            g2.drawImage(tile[tileNum].image, x, y, gp.tileSize, gp.tileSize, null);
            col++;
            x += gp.tileSize;

            //System.out.println(col + " " + row + " " + tileNum);

            if(col == gp.maxScreenCol){
                col = 0;
                x = 0;
                row++;
                y += gp.tileSize;
            }
        }
    }
    
}