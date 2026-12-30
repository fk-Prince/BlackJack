package org.example;

import Players.*;
import SwingComponents.Message;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.util.HashMap;

public class Game {
    private final JPanel mainPanel;
    private final MigLayout migLayout;
    private final HashMap<Integer, Boolean> list;
    private final HashMap<Integer, SeatPlayer> players = new HashMap<>();
    private final HashMap<Integer, Message> messages = new HashMap<>();

    private Dealer dealer;
    private Timer timer;

    private boolean isStarted;
    private boolean isDealerTurn = false;


    public Game(JPanel mainPanel, MigLayout migLayout, HashMap<Integer, Boolean> list, boolean isStarted) {
        this.mainPanel = mainPanel;
        this.isStarted = isStarted;
        this.migLayout = migLayout;
        this.list = list;
        distributeCards();
    }

    public void quitPlayer(int number) {
        if (players.get(number) != null) {
            players.get(number).restart();
            players.remove(number);
        }
        if (messages.get(number) != null) {
            mainPanel.remove(messages.remove(number));
            mainPanel.repaint();
        }
        if (isStarted) {
            if (players.isEmpty()) resetGame();
            else allPlayersStand();
        }
    }

    private void resetGame() {
        if (timer != null) {
            timer.stop();
        }
        for (SeatPlayer player : players.values()) {
            player.restart();
        }
        players.clear();
        for (Message msg : messages.values()) {
            mainPanel.remove(msg);
        }
        messages.clear();
        dealer.restart();
        isStarted = false;
        BlackJack.gameIsStarted = false;
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void distributeCards() {
        for (Integer number : list.keySet()) {
            players.put(number, new SeatPlayer(this, mainPanel, migLayout, getSeatX(number)));
        }
        dealer = new Dealer(mainPanel, migLayout);
    }

    private int getSeatX(int number) {
        return mainPanel.getWidth() * (number * 2 - 1) / (BlackJack.MAX_PLAYERS * 2);
    }

    public void allPlayersStand() {
        if (isDealerTurn) return;
        for (SeatPlayer player : players.values()) {
            if (!player.isStand()) {
                return;
            }
        }
        isDealerTurn = true;
        dealer.cardDistribute();
        timer = new Timer(200, evt -> {
            if (dealer.isStand()) {
                timer.stop();
                declareWinner();
            }
        });
        timer.setInitialDelay(3000);
        timer.start();
    }

    private void declareWinner() {
        for (Integer number : players.keySet()) {
            winnerAnnounce(number, winnerjudge(players.get(number)));
        }
        mainPanel.revalidate();
        mainPanel.repaint();

        timer = new Timer(5000, evt -> resetGame());
        timer.setRepeats(false);
        timer.start();
    }

    private String winnerjudge(Player player) {
        if (player.getScore() > 21) {
            return "YOU LOSE";
        }
        if (dealer.getScore() > 21) {
            return "YOU WON";
        }
        if (player.getScore() == dealer.getScore()) {
            return "TIE";
        }
        return player.getScore() > dealer.getScore() ? "YOU WON" : "YOU LOSE";
    }

    private void winnerAnnounce(int number, String result) {
        Message msg = new Message(result, !result.equals("YOU LOSE"));
        messages.put(number, msg);
        mainPanel.add(msg, "pos " + (getSeatX(number) - 90) + " 655");
    }
}
