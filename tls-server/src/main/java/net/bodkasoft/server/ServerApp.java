package net.bodkasoft.server;

import net.bodkasoft.server.network.ServerListener;

public class ServerApp {

    private static final int port = 8080;

    public static void main(String[] args) throws Exception {
        ServerListener server = new ServerListener(port);
        server.start();
    }
}