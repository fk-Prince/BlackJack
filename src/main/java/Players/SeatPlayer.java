package Players;

import SwingComponents.MyButton;
import SwingComponents.ScoreLabel;
import net.miginfocom.swing.MigLayout;
import org.example.Cards;
import org.example.Game;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Stack;

public class SeatPlayer extends Player {
    private int CARD_POSITION_X;
    private int CARD_POSITION_Y;

    private final Game game;
    private final JPanel mainPanel;
    private final MigLayout migLayout;
    private final int seatX;

    private ArrayList<Integer> totalNumber1 = new ArrayList<>();

    private Timer timer;

    private ScoreLabel field;
    private MyButton hit, stand;
    private JLabel label;
    private Stack<JLabel> stack = new Stack<>();

    public SeatPlayer(Game game, JPanel mainPanel, MigLayout migLayout, int seatX) {
        this.game = game;
        this.mainPanel = mainPanel;
        this.migLayout = migLayout;
        this.seatX = seatX;
        cardDistribute();
    }

    private void cardDistribute() {
        CARD_POSITION_X = 500;
        CARD_POSITION_Y = 50;
        label = numberGenerator();
        stack.add(label);
        this.setCardCount(1);

        int left = seatX - 30 - (getCardCount() - 1) * 8;
        for (int i = 0; i < stack.size() - 1; i++) {
            migLayout.setComponentConstraints(stack.get(i), "pos " + (left + i * 16) + " 490");
        }
        mainPanel.revalidate();

        int targetX = left + (getCardCount() - 1) * 16;
        int targetY = 490;

        timer = new Timer(CARD_DELAY, evt -> {
            CARD_POSITION_Y += 10;
            CARD_POSITION_X = 500 + (targetX - 500) * (CARD_POSITION_Y - 50) / (targetY - 50);
            migLayout.setComponentConstraints(label, "pos " + CARD_POSITION_X + " " + CARD_POSITION_Y);
            label.setLocation(CARD_POSITION_X, CARD_POSITION_Y);

            if (CARD_POSITION_Y == targetY) {
                timer.stop();
                if (getCardCount() == 1) {
                    cardDistribute();
                } else {
                    getTotalScore();
                    displayScore();
                    displayChoice();
                }
            }
        });
        timer.start();
    }

    private void displayScore() {
        if (field == null) {
            field = new ScoreLabel();
            mainPanel.add(field, "pos " + (seatX - 35) + " 600");
        }
        field.setText(getScore() > 21 ? "BUST" : String.valueOf(getScore()));
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void removeChoices() {
        if (hit != null && stand != null) {
            mainPanel.remove(hit);
            mainPanel.remove(stand);
            stand = null;
            hit = null;
            mainPanel.revalidate();
            mainPanel.repaint();
        }
    }

    private void displayChoice() {
        if (this.getScore() < 21) {
            hit = new MyButton("HIT");
            hit.addActionListener(e -> {
                removeChoices();
                cardDistribute();
            });
            hit.setPreferredSize(new Dimension(90, 40));
            mainPanel.add(hit, "pos " + (seatX - 95) + " 660");

            stand = new MyButton("STAND");
            stand.addActionListener(e -> {
                removeChoices();
                setStand(true);
                game.allPlayersStand();
            });
            stand.setPreferredSize(new Dimension(90, 40));
            mainPanel.add(stand, "pos " + (seatX + 5) + " 660");
            mainPanel.revalidate();
            mainPanel.repaint();
        } else {
            setStand(true);
            game.allPlayersStand();
        }
    }

    private JLabel numberGenerator() {
        int randomNumber = new Random().nextInt(10) + 1;
        totalNumber1.add(randomNumber);
        JLabel label = new JLabel(new Cards().getCard(randomNumber));
        mainPanel.add(label, "pos " + CARD_POSITION_X + " " + CARD_POSITION_Y, 0);
        label.setBounds(CARD_POSITION_X, CARD_POSITION_Y, 60, 87);
        return label;
    }

    private void getTotalScore() {
        int total = 0;
        for (Integer i : totalNumber1) {
            total += i;
        }
        this.setScore(total);
    }

    public void restart() {
        timer.stop();
        removeChoices();
        if (field != null) {
            mainPanel.remove(field);
            field = null;
        }
        for (JLabel i : stack) {
            mainPanel.remove(i);
        }
        stack.clear();
        mainPanel.revalidate();
        mainPanel.repaint();
    }
}
