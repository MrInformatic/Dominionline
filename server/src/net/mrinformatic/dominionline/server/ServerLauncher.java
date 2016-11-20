package net.mrinformatic.dominionline.server;

import com.esotericsoftware.kryonet.Connection;
import com.esotericsoftware.kryonet.Listener;
import com.esotericsoftware.kryonet.Server;
import net.mrinformatic.dominionline.logic.Game;

import java.io.IOException;

/**
 * Created by philipp on 11.11.16.
 */
public class ServerLauncher {
    private Game game;

    public static void main(String[] args){
        try {
            Server server = new Server();
            server.start();
            server.bind(54555,54777);

            server.addListener(new Listener(){
                @Override
                public void received(Connection connection, Object o) {
                    super.received(connection, o);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
