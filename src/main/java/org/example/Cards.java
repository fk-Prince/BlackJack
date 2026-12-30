package org.example;

import java.awt.*;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import javax.swing.*;

public class Cards {
    private static final ImageIcon[] cards = new ImageIcon[14];
    private static final ReentrantLock lock = new ReentrantLock(true);

    public static void loadCards() {
        new Thread(() -> {
            for (int i = 0; i < cards.length; i++) {
                loadCard(i);
            }
        }).start();
    }

    private static ImageIcon loadCard(int number) {
        lock.lock();
        try {
            if (cards[number] == null) {
                String path = number == 0 ? "/Image/back.jpg" : "/Image/" + number + ".png";
                Image image = new ImageIcon(Cards.class.getResource(path)).getImage();
                cards[number] = new ImageIcon(image.getScaledInstance(60, 87, Image.SCALE_SMOOTH));
            }
            return cards[number];
        } finally {
            lock.unlock();
        }
    }

    public ImageIcon getCard(int number) {
        if (number == 10) {
            return loadCard(new Random().nextInt(4) + 10);
        }
        return loadCard(number);
    }

    public ImageIcon getBack() {
        return loadCard(0);
    }
}
