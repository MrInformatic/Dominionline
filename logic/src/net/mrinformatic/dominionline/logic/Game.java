package net.mrinformatic.dominionline.logic;

import net.mrinformatic.dominionline.logic.card.Bronze;
import net.mrinformatic.dominionline.logic.card.Card;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Random;

/**
 * Created by philipp on 11.11.16.
 */
public class Game {
    public static final int MAX_PLAYERS = 4;
    public static final Random RANDOM = new Random();
    public static final Card[] CARDS = new Card[]{
        new Bronze()
    };

    private boolean started = false;

    private HashMap<Integer,Player> players = new HashMap<Integer,Player>(MAX_PLAYERS);
    private ArrayList<Integer> playerIDs = new ArrayList<>();
    private int currentPlayer;

    public Game(){
        for(int i=0;i<CARDS.length;i++){
            CARDS[i].setId(i);
        }
    }

    public void addPlayer(int playerId) {
        if(!started) {
            Player player = new Player(playerId);
            players.put(playerId, player);
            playerIDs.add(playerId);
        }
    }

    public void useCard(int playerId,int handCard){
        if(started&&playerIDs.get(currentPlayer)==playerId){
            players.get(playerId).useCard(handCard);
        }
    }

    public void buyCard(int playerId,int cardId){
        if(started&&playerIDs.get(currentPlayer)==playerId){
            players.get(playerId).buyCard(cardId);
        }
    }

    public void endTurn(int playerId){
        if(started&&playerIDs.get(currentPlayer)==playerId){
            players.get(playerId).endTurn();
            currentPlayer++;
            if(currentPlayer == playerIDs.size()){
                currentPlayer = 0;
            }
        }
    }

    public void start(){
        started = true;
    }

    public boolean isStarted(){
        return started;
    }
}
