import javax.swing.*;
import java.awt.event.*;

public class controles implements KeyListener{
    public int jogador2 = 300;
    public int jogador1 = 300;
    boolean Wpress = false;
    boolean Spress = false;
    boolean uppress = false;
    boolean downpress = false;
    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_W: Wpress = true; break;
            case KeyEvent.VK_S: Spress = true; break;
            case KeyEvent.VK_UP:uppress = true;  break;
            case KeyEvent.VK_DOWN:downpress = true; break;
        }
    }
    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_W: Wpress = false; break;
            case KeyEvent.VK_S: Spress = false; break;
            case KeyEvent.VK_UP:uppress = false;  break;
            case KeyEvent.VK_DOWN:downpress = false; break;
        }
    }
    public void atualiza_pos(){
        if(Wpress && jogador1 > 0){
            jogador1 -= 3;
        }
        if(Spress && jogador1 <540){
            jogador1 += 3;
        }
        if(uppress && jogador2 > 0){
            jogador2 -= 3;
        }
        if(downpress && jogador2 <540){
            jogador2 += 3;
        }
    }
}
