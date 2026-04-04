import javax.swing.*;
import java.awt.*;
public class bolinha {
    JLabel bolinha = new JLabel();
    Boolean cima = true;
    Boolean direita = true;
    public int posx = 650;
    public int posy = 370;
    public int tamanho = 20;
    public JLabel desenha_bola(int posx,int posy){
        bolinha.setBackground(new Color(255,255,255));
        bolinha.setBounds(posx,posy,tamanho,tamanho);
        bolinha.setOpaque(true);
        return bolinha;
    }
    void reset(){
        cima = !cima;
        posx = 650;
        posy = 370;
    }
    public void moviment(int posy1,int posy2){
        if(posx >= 1250 || posx <=0 ||(posy >= posy1 && posy <= posy1 +140 && posx == 100) || (posy >= posy2 && posy <= posy2 +140 && posx == 1180)){direita = !direita;}
        if(posy >= 660 || posy <=0 ){cima = !cima;}

        if(cima == true){posy++;}
        else{posy--;}

        if(direita == true){posx++;}
        else{posx--;}

        if(posx == 1){
            reset();
            direita = false;
        } else if (posx == 1240) {
            reset();
            direita = true;
        }
        bolinha.setLocation(posx,posy);
    }
}
