package net.mrinformatic.dominionline.logic;

import net.mrinformatic.dominionline.logic.card.Card;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

/**
 * Created by philipp on 11.11.16.
 */
public class Game {
    public static final int MAX_PLAYERS = 4;
    public static final Random RANDOM = new Random();
    public static final Card[] CARDS = new Card[]{

    };

    private ArrayList<Player> players = new ArrayList<Player>(MAX_PLAYERS);

    public Game(){
        for(int i=0;i<CARDS.length;i++){
            CARDS[i].setId(i);
        }
    }

    public void addPlayer(Player player){
        players.add(player);
    }

    public Player getPlayer(int playerId){
        return players.get(playerId);
    }
}
