package SwingComponents;

import javax.swing.*;
import java.awt.*;

public class MyButton2 extends JButton {

    public MyButton2(String text) {
        setText(text);
        setFont(new Font("Arial", Font.BOLD, 15));
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusable(false);
        setOpaque(false);
    }

    public void paintComponent(Graphics g) {

        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(getModel().isRollover() && isEnabled() ? Theme.GOLD : Theme.DARK);
        g2d.fillRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 50, 50);
        g2d.setColor(Theme.GOLD);
        g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 50, 50);


        setForeground(getModel().isRollover() ? Theme.DARK : Theme.WHITE);


        g2d.dispose();
        super.paintComponent(g);
    }

    public Dimension getPreferredSize() {
        return new Dimension(100, 50);
    }



}
