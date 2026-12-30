package Players;

import SwingComponents.ScoreLabel;
import net.miginfocom.swing.MigLayout;
import org.example.Cards;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Stack;

public class Dealer extends Player {
    private int CARD_POSITION_X;
    private int CARD_POSITION_Y;

    private final JPanel mainPanel;
    private final MigLayout migLayout;

    private ArrayList<Integer> totalNumber1 = new ArrayList<>();

    private Timer timer;
    private ScoreLabel field;
    private JLabel label;
    private Stack<JLabel> stack = new Stack<>();

    private int CARD_ONE;
    private int CARD_SECOND;

    public Dealer(JPanel mainPanel, MigLayout migLayout) {
        this.mainPanel = mainPanel;
        this.migLayout = migLayout;
        cardDistribute();

    }

    public void cardDistribute() {

        if (getScore() >= 17) {
            revealSecondCard();
            displayScore();
            setStand(true);
            return;
        }
        CARD_POSITION_X = 500;
        CARD_POSITION_Y = 50;
        this.setCardCount(1);
        label = numberGenerator();
        stack.push(label);
        getTotalScore();

        int targetX = 582 + getCardCount() * 20;
        int targetY = 140;

        timer = new Timer(CARD_DELAY, evt -> {
            CARD_POSITION_Y += 5;
            CARD_POSITION_X = 500 + (targetX - 500) * (CARD_POSITION_Y - 50) / (targetY - 50);
            migLayout.setComponentConstraints(label, "pos " + CARD_POSITION_X + " " + CARD_POSITION_Y);
            label.setLocation(CARD_POSITION_X, CARD_POSITION_Y);

            if (CARD_POSITION_Y == targetY) {
                timer.stop();
                if (getCardCount() == 1) {
                    cardDistribute();
                } else if (getCardCount() == 2) {
                    displayScore();
                } else {
                    if (getCardCount() == 3) {
                        revealSecondCard();
                    }
                    displayScore();
                    if (getScore() < 17) {
                        timer = new Timer(300, e -> cardDistribute());
                        timer.setRepeats(false);
                        timer.start();
                    } else {
                        setStand(true);
                    }
                }
            }
        });
        timer.start();
    }

    private void displayScore() {
        if (field == null) {
            field = new ScoreLabel();
            field.setText(String.valueOf(CARD_ONE));
            mainPanel.add(field, "pos 495 165");
        } else {
            field.setText(getScore() > 21 ? "BUST" : String.valueOf(getScore()));
        }
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void revealSecondCard() {
        stack.get(1).setIcon(new Cards().getCard(CARD_SECOND));
    }


    private JLabel numberGenerator() {
        int randomNumber = new Random().nextInt(10) + 1;
        totalNumber1.add(randomNumber);
        if (getCardCount() == 1) {
            CARD_ONE = randomNumber;
        } else if (getCardCount() == 2) {
            CARD_SECOND = randomNumber;
        }
        JLabel label = new JLabel(getCardCount() == 2 ? new Cards().getBack() : new Cards().getCard(randomNumber));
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
