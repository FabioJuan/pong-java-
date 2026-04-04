import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.AbstractAction;

class player extends JPanel{
    JLabel j1 = new JLabel();
    JLabel j2 = new JLabel();
    public JLabel p1(int posy){
        j1.setBackground(new Color(100,100,255));
        j1.setBounds(80,posy,20,140);
        j1.setOpaque(true);
        return j1;
    }
    public JLabel p2(int posy2){
        j2.setBackground(new Color(0,0,255));
        j2.setBounds(1200,posy2,20,140);
        j2.setOpaque(true);
        return j2;
    }
}
