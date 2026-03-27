package net.mrinformatic.dominionline;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import net.mrinformatic.dominionline.logic.card.Card;

/**
 * Created by philipp on 21.11.16.
 */
public class CardWidget extends WidgetGroup{
    private Card card;
    private Label label;
    private Image background;

    public CardWidget(Card card, Skin skin){
        super();
        this.card = card;

        background = new Image(skin,"card");
        background.setSize(2,3);
        background.setOrigin(Align.center);
        //background.setPosition(0-background.getOriginX(),0-background.getOriginY());
        addActor(background);

        //label = new Label(card.getName()+" : "+card.getValue(),skin);
        //label.setFontScale(0.1f);
        //label.setPosition(-10,-10);
        //addActor(label);
    }

    public Card getCard() {
        return card;
    }
}
