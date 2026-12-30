package SwingComponents;

import javax.swing.*;
import java.awt.*;

public class Message extends JPanel {

    private String text;
    private boolean bln;

    public Message(String text, boolean bln) {
        this.text = text;
        this.bln = bln;
        setOpaque(false);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(text.equals("TIE") ? Theme.DARK : bln ? Theme.WIN : Theme.LOSE);
        g2d.fillRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 20, 20);
        g2d.setColor(Theme.GOLD);
        g2d.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 20, 20);

        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.setColor(Theme.WHITE);
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(text, (getWidth() - fm.stringWidth(text)) / 2, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());

        g2d.dispose();

    }

    public Dimension getPreferredSize() {
        return new Dimension(180, 50);
    }

}
