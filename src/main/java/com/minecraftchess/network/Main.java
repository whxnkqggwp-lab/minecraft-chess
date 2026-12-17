
package com.minecraftchess.network;

import org.java_websocket.server.WebSocketServer;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;

import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) {

        int port = Integer.parseInt(
            System.getenv().getOrDefault("PORT", "8080")
        );

        WebSocketServer server = new WebSocketServer(
            new InetSocketAddress("0.0.0.0", port)
        ) {
            @Override
            public void onOpen(
                WebSocket connection,
                ClientHandshake handshake
            ) {
                System.out.println("Chess client connected");
                connection.send("CHESS_SERVER_READY");
            }

            @Override
            public void onClose(
                WebSocket connection,
                int code,
                String reason,
                boolean remote
            ) {
                System.out.println("Chess client disconnected");
            }

            @Override
            public void onMessage(
                WebSocket connection,
                String message
            ) {
                System.out.println("Received: " + message);

                if ("PING".equals(message)) {
                    connection.send("PONG");
                }
            }

            @Override
            public void onError(
                WebSocket connection,
                Exception error
            ) {
                System.err.println("Network error: " + error.getMessage());
            }

            @Override
            public void onStart() {
                System.out.println(
                    "Minecraft Chess Network started on port " + port
                );
            }
        };

        server.start();
    }
}
