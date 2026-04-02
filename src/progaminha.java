import javax.swing.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.AbstractAction;

public class progaminha {
    janela janela_prog = new janela();
    void main(){
        
        JFrame frames = janela_prog.tela();
        Timer temporizador = new Timer();
        TimerTask anima = new TimerTask() {
            @Override
            public void run() {
                janela_prog.posiy1++;
                janela_prog.jogador1.setLocation(80,janela_prog.posiy1);
            }
        };
        temporizador.scheduleAtFixedRate(anima,5,16);
    }
}


