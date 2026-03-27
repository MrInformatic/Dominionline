package net.mrinformatic.dominionline;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.SkinLoader;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import net.mrinformatic.dominionline.logic.Game;

import javax.smartcardio.Card;
import java.util.LinkedList;

/**
 * Created by philipp on 21.11.16.
 */
public class MainScreen implements Screen {
    private SpriteBatch batch;
    private Stage stage;
    private Skin skin;
    private AssetManager assetManager;
    private StandartViewport viewport;

    private CardWidget[] moneyCards;
    private CardWidget[] actionCards;
    private CardWidget[] pointCards;
    private CardWidget disposeStack;
    private CardWidget supplierStack;
    private LinkedList<CardWidget> handCards = new LinkedList<>();
    private LinkedList<CardWidget> usedCards = new LinkedList<>();

    @Override
    public void show() {
        assetManager = new AssetManager();
        assetManager.load("skin.json",Skin.class,new SkinLoader.SkinParameter("gui.atlas"));
        assetManager.finishLoading();

        skin = assetManager.get("skin.json",Skin.class);

        batch = new SpriteBatch();

        stage = new Stage();
        viewport = new StandartViewport(24,true);
        stage.setViewport(viewport);

        disposeStack = new CardWidget(Game.CARDS[0],skin);
        stage.addActor(disposeStack);
        disposeStack.setPosition(17,5);

        supplierStack = new CardWidget(Game.CARDS[0],skin);
        stage.addActor(supplierStack);
        supplierStack.setPosition(5,5);

        handCards.add(new CardWidget(Game.CARDS[0],skin));
        handCards.add(new CardWidget(Game.CARDS[0],skin));
        handCards.add(new CardWidget(Game.CARDS[0],skin));
        handCards.add(new CardWidget(Game.CARDS[0],skin));
        handCards.add(new CardWidget(Game.CARDS[0],skin));

        int i=0;
        for(CardWidget handCard : handCards){
            stage.addActor(handCard);
            handCard.setPosition(5+i*3,1);
            i++;
        }

        usedCards.add(new CardWidget(Game.CARDS[0],skin));

        i=0;
        for(CardWidget usedCard : usedCards){
            stage.addActor(usedCard);
            usedCard.setPosition(11+i*3,9);
            i++;
        }

        pointCards = new CardWidget[]{
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin)
        };

        i=0;
        for(CardWidget pointCard : pointCards){
            stage.addActor(pointCard);
            pointCard.setPosition(1,10+4*i);
            i++;
        }

        actionCards = new CardWidget[]{
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin)
        };

        i=0;
        for(CardWidget actionCard : actionCards){
            stage.addActor(actionCard);
            if(i<5) {
                actionCard.setPosition(5+3*i, 18);
            }else{
                actionCard.setPosition(5+3*(i-5), 14);
            }
            i++;
        }

        moneyCards = new CardWidget[]{
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin),
                new CardWidget(Game.CARDS[0],skin)
        };

        i=0;
        for(CardWidget moneyCard : moneyCards){
            stage.addActor(moneyCard);
            moneyCard.setPosition(21,10+4*i);
            i++;
        }
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(1f, 1f, 0.5f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();

        batch.begin();

        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.resize(width,height);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
