package SwingComponents;

import javax.swing.*;
import java.awt.*;

public class ScoreLabel extends JLabel {

    public ScoreLabel() {
        setHorizontalAlignment(SwingConstants.CENTER);
        setFont(new Font("Arial", Font.BOLD, 17));
        setForeground(Theme.WHITE);
    }

    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Theme.DARK);
        g2d.fillRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 30, 30);
        g2d.setColor(Theme.GOLD);
        g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 30, 30);

        g2d.dispose();
        super.paintComponent(g);
    }

    public Dimension getPreferredSize() {
        return new Dimension(70, 32);
    }

}
