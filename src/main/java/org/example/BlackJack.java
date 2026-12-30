package org.example;

import SwingComponents.MyButton;
import SwingComponents.MyButton2;
import SwingComponents.TablePanel;
import SwingComponents.Theme;
import com.formdev.flatlaf.FlatDarkLaf;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class BlackJack extends JFrame {

    private Game game;
    private JPanel mainPanel;
    private JPanel seatPanel;
    private MigLayout migLayout;
    private CardLayout cardLayout;

    public static final int MAX_PLAYERS = 6;

    public static boolean gameIsStarted = false;
    private final HashMap<Integer, Boolean> list = new HashMap<>();
    private final ArrayList<MyButton> seats = new ArrayList<>();
    private boolean isDragged = false;


    public BlackJack() {
        init();
        initComponents();
        setVisible(true);
        Cards.loadCards();
    }

    private void initComponents() {
        migLayout = new MigLayout("insets 0 0 0 0,fill");
        mainPanel = new TablePanel(migLayout, MAX_PLAYERS);

        initPlayersTable();
        optionButton();

        cardLayout = new CardLayout();
        setLayout(cardLayout);
        add(new MainMenu(e -> cardLayout.show(getContentPane(), "TABLE")), "MENU");
        add(mainPanel, "TABLE");
    }

    public void optionButton() {
        MyButton2 start = getOption("START");
        start.addActionListener(e -> {
            if (gameIsStarted) return;
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "NO PLAYERS TO START");
            } else {
                gameIsStarted = true;
                game = new Game(mainPanel, migLayout, list, gameIsStarted);
                mainPanel.repaint();
            }
        });
        mainPanel.add(start, "pos 30 30");

        MyButton2 menu = getOption("MENU");
        menu.addActionListener(e -> cardLayout.show(getContentPane(), "MENU"));
        mainPanel.add(menu, "pos 140 30");
    }

    private MyButton2 getOption(String text) {
        return new MyButton2(text) {
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                setEnabled(!gameIsStarted);
            }
        };
    }

    private void initPlayersTable() {
        seatPanel = new JPanel(new MigLayout("insets 0 0 0 0,gap 0,fill"));
        seatPanel.setBackground(Theme.DARK);
        seatPanel.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, Theme.GOLD));
        for (int i = 0; i < MAX_PLAYERS; i++) {
            seats.add(getButton(i % 4 + 1));
        }
        displaySeats();
        mainPanel.add(seatPanel, "south, h 10%");
    }

    private void displaySeats() {
        seatPanel.removeAll();
        for (int i = 0; i < seats.size(); i++) {
            seatPanel.add(seats.get(i), "cell " + i + " 0, al center");
        }
        seatPanel.revalidate();
        seatPanel.repaint();
    }

    private MyButton getButton(int imageNumber) {
        MyButton player = new MyButton("SIT");
        player.setPreferredSize(new Dimension(190, 50));
        player.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        player.addActionListener(e -> {
            if (!isDragged) {
                activePlayer(player, imageNumber);
            }
        });
        dragSeat(player);
        return player;
    }

    private void dragSeat(MyButton player) {
        MouseAdapter drag = new MouseAdapter() {
            private int startX;

            public void mousePressed(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;
                startX = e.getX();
                isDragged = false;
            }

            public void mouseDragged(MouseEvent e) {
                if (!SwingUtilities.isLeftMouseButton(e)) return;
                int move = e.getX() - startX;
                if (!isDragged && Math.abs(move) < 5) return;
                if (!isDragged && !gameIsStarted) {
                    seatPanel.setComponentZOrder(player, 0);
                }
                isDragged = true;
                if (gameIsStarted) return;
                int maxX = seatPanel.getWidth() - player.getWidth();
                player.setLocation(Math.max(0, Math.min(maxX, player.getX() + move)), player.getY());
            }

            public void mouseReleased(MouseEvent e) {
                if (isDragged && e.getButton() == MouseEvent.BUTTON1) {
                    int center = player.getX() + player.getWidth() / 2;
                    if (gameIsStarted) displaySeats();
                    else moveSeat(seats.indexOf(player), center * MAX_PLAYERS / seatPanel.getWidth());
                    isDragged = false;
                }
            }
        };
        player.addMouseListener(drag);
        player.addMouseMotionListener(drag);
    }

    private void moveSeat(int from, int to) {
        Boolean fromPlayer = list.remove(from + 1);
        Boolean toPlayer = list.remove(to + 1);
        if (fromPlayer != null) list.put(to + 1, true);
        if (toPlayer != null) list.put(from + 1, true);
        Collections.swap(seats, from, to);
        displaySeats();
    }

    private void activePlayer(MyButton myButton, int imageNumber) {
        int playerNumber = seats.indexOf(myButton) + 1;
        if (list.containsKey(playerNumber)) {
            int choice = JOptionPane.showConfirmDialog(this, "DO YOU WANT TO EXIT", "CONFIRMATION", JOptionPane.YES_NO_OPTION);
            if (choice == 0) {
                sitPlayer(playerNumber, myButton, imageNumber, false);
                if (game != null) {
                    game.quitPlayer(playerNumber);
                }
            }
        } else {
            sitPlayer(playerNumber, myButton, imageNumber, true);
        }
    }

    private void sitPlayer(int playerNumber, MyButton myButton, int imageNumber, boolean sit) {
        myButton.setText(sit ? "EXIT" : "SIT");
        myButton.setImage("/Image/player" + imageNumber + ".png");
        if (!sit) list.remove(playerNumber);
        else list.put(playerNumber, true);
    }


    private void init() {
        setSize(1300, 900);
        setTitle("BLACK JACK");
        setIconImage(new ImageIcon(getClass().getResource("/Image/stackofcards.png")).getImage());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
    }

    public static void main(String[] args) {
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(BlackJack::new);
    }
}
