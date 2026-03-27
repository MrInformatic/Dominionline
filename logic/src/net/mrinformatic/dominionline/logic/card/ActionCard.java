package net.mrinformatic.dominionline.logic.card;

import net.mrinformatic.dominionline.logic.Player;

/**
 * Created by philipp on 11.11.16.
 */
public abstract class ActionCard extends Card {
    public abstract void use(Player player);
}
