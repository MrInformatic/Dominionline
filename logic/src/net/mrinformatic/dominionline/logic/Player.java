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

    public void Player(){

    }

    public void buyCard(int card){

    }

    public void endTurn(){
        while(!handStack.isEmpty()){
            disposeStack.add(handStack.remove());
        }
        addHandCards(5);
    }

    public void addHandCard(){
        if(supplierStack.size()==0){
            supplierStack = disposeStack;
            disposeStack = new LinkedList<Integer>();
        }
        int card = supplierStack.remove(Game.RANDOM.nextInt(supplierStack.size()));
        addHandCard();
    }

    public void addHandCard(int card){
        if(Game.CARDS[card] instanceof MoneyCard){
            money += ((MoneyCard)Game.CARDS[card]).getMoney();
        }
        handStack.add(card);
    }

    public void addHandCards(int amount){
        for(int i=0;i<amount;i++){
            addHandCard();
        }
    }

    public void useCard(int handIndex){
        int card = handStack.get(handIndex);
        if(Game.CARDS[card] instanceof ActionCard){
            ((ActionCard)Game.CARDS[card]).use(this);
            handStack.remove(handIndex);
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
