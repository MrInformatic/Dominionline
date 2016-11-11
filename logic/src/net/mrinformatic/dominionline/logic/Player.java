package net.mrinformatic.dominionline.logic;

import net.mrinformatic.dominionline.logic.card.ActionCard;
import net.mrinformatic.dominionline.logic.card.MoneyCard;

import java.util.LinkedList;

/**
 * Created by philipp on 11.11.16.
 */
public class Player {
    private int money;
    private int purchasesCount;
    private int actionCount;
    private LinkedList<Integer> supplierStack = new LinkedList<Integer>();
    private LinkedList<Integer> handStack = new LinkedList<Integer>();
    private LinkedList<Integer> disposeStack = new LinkedList<Integer>();

    public void buyCard(int card){

    }

    public void addHandCard(){
        int card = supplierStack.remove(Game.random.nextInt(supplierStack.size()));
        addHandCard();
    }

    public void addHandCard(int card){
        if(Game.CARDS[card] instanceof MoneyCard){
            money += ((MoneyCard)Game.CARDS[card]).getMoney();
        }
        handStack.add(card);
    }

    public void addCards(int amount){
        for(int i=0;i<amount;i++){
            addHandCard();
        }
    }

    public void useCard(int handIndex){
        if(Game.CARDS[handStack.get(handIndex)] instanceof ActionCard){
            ((ActionCard)Game.CARDS[handStack.get(handIndex)]).use(this);
        }
    }

    public int getMoney() {
        return money;
    }

    public int getPurchasesCount() {
        return purchasesCount;
    }

    public int getActionCount() {
        return actionCount;
    }
}
