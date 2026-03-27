package net.mrinformatic.dominionline.logic.card;

/**
 * Created by philipp on 21.11.16.
 */
public class Bronze extends MoneyCard{
    @Override
    public int getMoney() {
        return 1;
    }

    @Override
    public int getValue() {
        return 0;
    }

    @Override
    public String getName() {
        return "Bronze";
    }
}
