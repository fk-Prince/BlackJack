package org.example;

import SwingComponents.MyButton;
import SwingComponents.TablePanel;
import SwingComponents.Theme;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainMenu extends TablePanel {

    private final ActionListener play;

    public MainMenu(ActionListener play) {
        super(new MigLayout("wrap,align center center"), 0);
        this.play = play;
        displayMenu();
    }

    private void displayMenu() {
        removeAll();
        addCards();
        addText("BLACK JACK", 70, 40, Theme.GOLD);
        addButton("PLAY", play);
        addButton("CREDITS", e -> displayCredits());
        addButton("EXIT", e -> System.exit(0));
        revalidate();
        repaint();
    }

    private void displayCredits() {
        removeAll();
        addText("CREDITS", 70, 40, Theme.GOLD);
        addText("GAME DEVELOPER", 20, 5, Theme.WHITE);
        addText("PRINCE", 45, 40, Theme.WHITE);
        addButton("BACK", e -> displayMenu());
        revalidate();
        repaint();
    }

    private void addCards() {
        JPanel panel = new JPanel(new MigLayout("insets 0 0 0 0,gap 10"));
        panel.setOpaque(false);
        panel.add(new JLabel(new Cards().getCard(1)));
        panel.add(new JLabel(new Cards().getCard(11)));
        add(panel, "al center, gapbottom 15");
    }

    private void addText(String text, int size, int gap, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, size));
        label.setForeground(color);
        add(label, "al center, gapbottom " + gap);
    }

    private void addButton(String text, ActionListener listener) {
        MyButton button = new MyButton(text);
        button.setPreferredSize(new Dimension(250, 50));
        button.addActionListener(listener);
        add(button, "al center, gapbottom 10");
    }
}
