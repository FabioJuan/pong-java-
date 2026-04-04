import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class janela {
    JFrame frame = new JFrame();
    player jogadores = new player();
    controles control = new controles();
    JLabel jogador1 = jogadores.p1(control.jogador1);
    JLabel jogador2 = jogadores.p2(control.jogador2);
    bolinha bolinhaa = new bolinha();
    
    JLabel bola = bolinhaa.desenha_bola(bolinhaa.posx,bolinhaa.posy);
    public JFrame tela (){
        final int tamanhox = 1280;//tamanho padrão xz
        final int  tamanhoy = 720;//tamanho padrão y
        bolinhaa.tamanho = 20;
        jogador1.getWidth();
            frame.setSize(tamanhox,tamanhoy);// atribui o tamanho padrãp da frame
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//fecha ao clicar
            frame.setResizable(false); // n deixa mudar de tamanho
            frame.setVisible(true);//deixa visivel

            ImageIcon icone = new ImageIcon("icone.jpeg");// escolhe a imagem
            frame.setIconImage(icone.getImage());// coloca a imagem no icone
            frame.getContentPane().setBackground(new Color(0,0,0));
            frame.setVisible(true);
            frame.addKeyListener(control);
            frame.add(jogador1);
            frame.add(jogador2);
            frame.add(bola);
            return frame;
    }
}
