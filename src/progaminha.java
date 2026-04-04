import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class progaminha {
    janela janela_prog = new janela();
    void main(){
//n sei pq quando começo a gravar a bolinha buga kkkkkkkkkkkkkkk
        JFrame frames = janela_prog.tela();
        Timer temporizador = new Timer();
        TimerTask anima = new TimerTask() {
            @Override
            public void run() {
                janela_prog.bolinhaa.tamanho = 20;
                janela_prog.control.atualiza_pos();
                janela_prog.jogador1.setLocation(80,janela_prog.control.jogador1);
                janela_prog.jogador2.setLocation(1200,janela_prog.control.jogador2);
                janela_prog.bolinhaa.moviment(janela_prog.control.jogador1, janela_prog.control.jogador2);

                Toolkit.getDefaultToolkit().sync();// deixa o fps estavel
            }
        };
        temporizador.scheduleAtFixedRate(anima,0,7);

    }

}


