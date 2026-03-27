package net.mrinformatic.dominionline.server;

import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.esotericsoftware.kryonet.Server;
import net.mrinformatic.dominionline.logic.Game;
import net.mrinformatic.dominionline.logic.Player;
import net.mrinformatic.networking.*;

import java.io.IOException;
import java.util.*;

/**
 * Created by philipp on 11.11.16.
 */
public class ServerLauncher {
    private Game game = new Game();

    public static void main(String[] args){
        new ServerLauncher();
    }

    public ServerLauncher(){
        try {
            Server server = new Server();
            server.start();
            server.bind(54555,54777);

            server.addListener(new Listener(){
                @Override
                public void received(Connection connection, Object o) {
                    super.received(connection, o);
                    if(o instanceof JoinLobbyRequest){
                        game.addPlayer(connection.getID());
                    }if(o instanceof EndTurnRequest){
                        game.endTurn(connection.getID());
                    }if(o instanceof StartGameRequest){
                        game.start();
                    }if(o instanceof BuyCardRequest){
                        game.buyCard(connection.getID(),((BuyCardRequest) o).card);
                    }if(o instanceof UseCardRequest){
                        game.useCard(connection.getID(),((UseCardRequest) o).handIndex);
                    }
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
