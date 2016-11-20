package net.mrinformatic.dominionline.logic.card;

/**
 * Created by philipp on 11.11.16.
 */
public abstract class Card {
    private int id;

    public void setId(int id) {
        this.id = id;
    }

    public int getID(){
        return id;
    }

    public abstract int getValue();
    public abstract String getName();
}
