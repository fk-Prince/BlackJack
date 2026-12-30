package SwingComponents;

import net.miginfocom.swing.MigLayout;
import org.example.Cards;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class TablePanel extends JPanel {

    private static final Image tableImage = new ImageIcon(TablePanel.class.getResource("/Image/table.jpg")).getImage();
    private static final Image dealerImage = new ImageIcon(TablePanel.class.getResource("/Image/dealer.png")).getImage();
    private final int seats;
    private BufferedImage background;

    public TablePanel(MigLayout migLayout, int seats) {
        super(migLayout);
        this.seats = seats;
    }

    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        double scale = g2d.getTransform().getScaleX();
        int width = (int) Math.ceil(getWidth() * scale);
        int height = (int) Math.ceil(getHeight() * scale);

        if (background == null || background.getWidth() != width || background.getHeight() != height) {
            createBackground(width, height, scale);
        }

        g2d.drawImage(background, 0, 0, getWidth(), getHeight(), this);
        g2d.dispose();
    }

    private void createBackground(int width, int height, double scale) {
        background = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = background.createGraphics();
        g2d.scale(scale, scale);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        g2d.drawImage(tableImage, 0, 0, getWidth(), getHeight(), this);
        if (seats > 0) {
            g2d.drawImage(dealerImage, getWidth() / 2 - 50, 25, 100, 100, this);
            g2d.drawImage(new Cards().getBack().getImage(), 500, 50, this);

            g2d.setColor(Theme.GOLD);
            drawText(g2d, "BLACK JACK", new Font("Arial", Font.BOLD, 48), 360);
            drawText(g2d, "CLICK A SEAT TO SIT  -  DRAG A SEAT TO MOVE", new Font("Arial", Font.PLAIN, 15), 392);

            g2d.setColor(Theme.GOLD_LINE);
            g2d.setStroke(new BasicStroke(2));
            for (int i = 0; i < seats; i++) {
                int seatX = getWidth() * (i * 2 + 1) / (seats * 2);
                g2d.drawRoundRect(seatX - 60, 480, 120, 107, 16, 16);
            }
        }
        g2d.dispose();
    }

    private void drawText(Graphics2D g2d, String text, Font font, int y) {
        g2d.setFont(font);
        g2d.drawString(text, (getWidth() - g2d.getFontMetrics().stringWidth(text)) / 2, y);
    }

}
