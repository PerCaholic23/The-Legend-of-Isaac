import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{

    GamePanel gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed;

    public KeyHandler(GamePanel gp){
        this.gp = gp;
    }
    
    @Override
    public void keyTyped(KeyEvent e){

    }

    @Override
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode(); //return number of the key that was pressed

        //TITLE STATE
        if(gp.gameState == gp.titleState){
            if(code == KeyEvent.VK_W){
                gp.ui.commandNum--;
                if(gp.ui.commandNum < 0){
                    gp.ui.commandNum = 1;
                }
            }

            if(code == KeyEvent.VK_S){
                gp.ui.commandNum++;
                if(gp.ui.commandNum > 1){
                    gp.ui.commandNum = 0;
                }
            }

            if(code == KeyEvent.VK_ENTER){
                if(gp.ui.commandNum == 0){
                    gp.gameState = gp.playState;
                    gp.playMusic(0);
                }
                if(gp.ui.commandNum == 1){
                    System.exit(0);
                }
            }
        }

        //PLAY STATE
        if(gp.gameState == gp.playState){
            if(code == KeyEvent.VK_W){
            upPressed = true;
            }

            if(code == KeyEvent.VK_A){
                leftPressed = true;
            }

            if(code == KeyEvent.VK_S){
                downPressed = true;
            }

            if(code == KeyEvent.VK_D){
                rightPressed = true;
            }
        }

        //GAME OVER OR WIN STATE
        if(gp.gameState == gp.gameOverState || gp.gameState == gp.winState){
            if(code == KeyEvent.VK_W){
                gp.ui.commandNum--;
                if(gp.ui.commandNum < 0){
                    gp.ui.commandNum = 1;
                }
            }

            if(code == KeyEvent.VK_S){
                gp.ui.commandNum++;
                if(gp.ui.commandNum > 1){
                    gp.ui.commandNum = 0;
                }
            }

            if(code == KeyEvent.VK_ENTER){
                if(gp.ui.commandNum == 0){
                    gp.resetGame();
                    gp.gameState = gp.playState;
                    
                }
                if(gp.ui.commandNum == 1){
                    System.exit(0);
                }
            }
        }
        
        
    }

    @Override
    public void keyReleased(KeyEvent e){

        int code = e.getKeyCode();

        if(gp.gameState == gp.playState){
            if(code == KeyEvent.VK_W){
            upPressed = false;
            }

            if(code == KeyEvent.VK_A){
                leftPressed = false;
            }

            if(code == KeyEvent.VK_S){
                downPressed = false;
            }

            if(code == KeyEvent.VK_D){
                rightPressed = false;
            }
        }
    }

    public void resetKeys() {
        upPressed = false;
        downPressed = false;
        leftPressed = false;
        rightPressed = false;
    }

}
