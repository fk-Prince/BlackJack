package SwingComponents;

import javax.swing.*;
import java.awt.*;

public class MyButton extends JButton {

    private boolean isPlayer = false;
    private Image image;

    public MyButton(String text) {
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

        g2d.setColor(getModel().isRollover() ? Theme.GOLD : Theme.DARK);
        g2d.fillRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 20, 20);


        setForeground(getModel().isRollover() ? Theme.DARK : Theme.WHITE);
        g2d.setColor(Theme.GOLD);
        g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 20, 20);

        if (isPlayer) {
            g2d.drawImage(image, 12, 5, 40, 40, this);
        }

        g2d.dispose();
        super.paintComponent(g);
    }


    public void setImage(String image) {
        Image player = new ImageIcon(getClass().getResource(image)).getImage();
        this.image = new ImageIcon(player.getScaledInstance(40, 40, Image.SCALE_SMOOTH)).getImage();
        isPlayer = !isPlayer;
    }

}
