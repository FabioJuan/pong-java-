import javax.swing.*;
import java.awt.*;
public class janela {
    int posiy1;
    int posiy2;
    JFrame frame = new JFrame();
    JLabel jogador1 = new player().p1(posiy1);
    JLabel jogador2 = new player().p2(posiy2);
    public JFrame tela (){
        int tamanhox = 1280;//tamanho padrão xz
        int tamanhoy = 720;//tamanho padrão y
        jogador1 = new player().p1(posiy1);
        jogador2 = new player().p2(posiy2);
            frame.setSize(tamanhox,tamanhoy);// atribui o tamanho padrãp da frame
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//fecha ao clicar
            frame.setResizable(false); // n deixa mudar de tamanho
            frame.setVisible(true);//deixa visivel

            ImageIcon icone = new ImageIcon("icone.jpeg");// escolhe a imagem
            frame.setIconImage(icone.getImage());// coloca a imagem no icone
            frame.getContentPane().setBackground(new Color(0,0,0));
            frame.setVisible(true);
            frame.add(jogador2);
            frame.add(jogador1);
            return frame;
    }
}
