package Players;

public class Player {
    protected static final int CARD_DELAY = 10;

    private boolean stand;
    private int score;
    private int cardCount = 0;

    public int getCardCount() {
        return cardCount;
    }

    public void setCardCount(int cardCount) {
        this.cardCount += cardCount;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isStand() {
        return stand;
    }

    public void setStand(boolean stand) {
        this.stand = stand;
    }




}
